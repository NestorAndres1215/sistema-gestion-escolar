
package com.colegio.gestionescolar.modules.auth.application.service;

import com.colegio.gestionescolar.modules.auth.application.dto.response.SessionResponse;
import com.colegio.gestionescolar.modules.auth.application.mapper.SessionMapper;
import com.colegio.gestionescolar.shared.enums.StateEnum;
import com.colegio.gestionescolar.modules.auth.domain.model.Session;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.SessionRepositoryPort;
import com.colegio.gestionescolar.modules.auth.domain.port.usecase.SessionUseCase;
import com.colegio.gestionescolar.shared.cache.port.RedisPort;
import com.colegio.gestionescolar.shared.exception.general.ResourceNotFoundException;
import com.colegio.gestionescolar.shared.security.port.RefreshTokenPort;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SessionService implements SessionUseCase {

    private final SessionRepositoryPort sessionRepositoryPort;
    private final SessionMapper sessionMapper;
    private final RefreshTokenPort refreshTokenService;
    private final RedisPort redisPort;

    private static final Duration CACHE_EXPIRATION = Duration.ofMinutes(5);

    private static final String CACHE_SESSIONS_BY_USER = "cache:sessions:user:";
    private static final String CACHE_SESSION_BY_ID = "cache:sessions:id:";

    @Override
    public List<SessionResponse> findByUserId(Long userId) {

        // Caché: consulta y guarda las sesiones del usuario.
        String cacheKey = CACHE_SESSIONS_BY_USER + userId;

        List<SessionResponse> cachedSessions = redisPort.findList(
                cacheKey,
                SessionResponse.class
        );

        if (cachedSessions != null) {
            return cachedSessions;
        }

        List<SessionResponse> sessions = sessionRepositoryPort.findByUserId(userId)
                .stream()
                .map(sessionMapper::toResponse)
                .toList();

        redisPort.saveList(cacheKey, sessions, CACHE_EXPIRATION);

        return sessions;
    }

    @Override
    public SessionResponse findById(Long sessionId, Long userId) {

        // Caché: consulta y guarda la sesión por ID y usuario.
        String cacheKey = CACHE_SESSION_BY_ID + userId + ":" + sessionId;

        SessionResponse cachedSession = redisPort.find(
                cacheKey,
                SessionResponse.class
        );

        if (cachedSession != null) {
            return cachedSession;
        }

        SessionResponse session = sessionMapper.toResponse(
                getSessionByIdAndUserId(sessionId, userId)
        );

        redisPort.save(cacheKey, session, CACHE_EXPIRATION);

        return session;
    }

    private Session getSessionByIdAndUserId(Long sessionId, Long userId) {
        return sessionRepositoryPort.findByIdAndUserId(sessionId, userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Sesión no encontrada"
                ));
    }

    @Override
    public void revoke(Long sessionId, Long userId) {

        Session session = getSessionByIdAndUserId(sessionId, userId);

        if (session.getStatus() == StateEnum.ACTIVE) {

            session.setStatus(StateEnum.REVOKED);
            session.setRevokedAt(LocalDateTime.now());

            sessionRepositoryPort.save(session);
        }

        // Caché: invalida las consultas de la sesión y del usuario.
        invalidateSessionCache(sessionId, userId);

        // Eliminar Refresh Token de Redis.
        refreshTokenService.revoke(sessionId);
    }

    @Override
    public void revokeAll(Long userId) {

        List<Session> sessions = sessionRepositoryPort
                .findByUserIdAndStatus(userId, StateEnum.ACTIVE);

        LocalDateTime now = LocalDateTime.now();

        sessions.forEach(session -> {
            session.setStatus(StateEnum.REVOKED);
            session.setRevokedAt(now);
        });

        sessions.forEach(sessionRepositoryPort::save);

        // Caché: invalida las consultas de las sesiones del usuario.
        redisPort.delete(CACHE_SESSIONS_BY_USER + userId);

        sessions.forEach(session -> {
            redisPort.delete(
                    CACHE_SESSION_BY_ID + userId + ":" + session.getId()
            );

            // Eliminar Refresh Token de Redis.
            refreshTokenService.revoke(session.getId());
        });
    }

    private void invalidateSessionCache(Long sessionId, Long userId) {
        redisPort.delete(CACHE_SESSIONS_BY_USER + userId);
        redisPort.delete(CACHE_SESSION_BY_ID + userId + ":" + sessionId);
    }

    @Override
    public List<SessionResponse> findByUsername(String username) {
        return sessionRepositoryPort.findByUsername(username)
                .stream()
                .map(sessionMapper::toResponse)
                .toList();
    }
}
