package com.colegio.gestionescolar.modules.auth.application.service;

import com.colegio.gestionescolar.modules.auth.application.dto.response.SessionResponse;
import com.colegio.gestionescolar.modules.auth.application.mapper.SessionMapper;
import com.colegio.gestionescolar.modules.auth.domain.enums.StateEnum;
import com.colegio.gestionescolar.modules.auth.domain.model.Session;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.SessionRepositoryPort;
import com.colegio.gestionescolar.modules.auth.domain.port.usecase.SessionUseCase;
import com.colegio.gestionescolar.shared.exception.general.ResourceNotFoundException;
import com.colegio.gestionescolar.shared.security.port.RefreshTokenPort;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SessionService implements SessionUseCase {

    private final SessionRepositoryPort sessionRepositoryPort;
    private final SessionMapper sessionMapper;
    private final RefreshTokenPort refreshTokenService;

    @Override
    public List<SessionResponse> findByUserId(Long userId) {
        return sessionRepositoryPort.findByUserId(userId)
                .stream()
                .map(sessionMapper::toResponse)
                .toList();
    }

    @Override
    public SessionResponse findById(Long sessionId, Long userId) {
        return sessionMapper.toResponse(getSessionByIdAndUserId(sessionId, userId));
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

        // Eliminar Refresh Token de Redis
        refreshTokenService.revoke(sessionId);
    }

    @Override
    @Transactional
    public void revokeAll(Long userId) {

        List<Session> sessions = sessionRepositoryPort
                .findByUserIdAndStatus(userId, StateEnum.ACTIVE);

        LocalDateTime now = LocalDateTime.now();

        sessions.forEach(session -> {
            session.setStatus(StateEnum.REVOKED);
            session.setRevokedAt(now);
        });

        sessions.forEach(sessionRepositoryPort::save);

        // Eliminar todos los Refresh Tokens de Redis
        sessions.forEach(session ->
                refreshTokenService.revoke(session.getId())
        );
    }

}
