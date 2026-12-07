
package com.colegio.gestionescolar.modules.application.service;

import com.colegio.gestionescolar.modules.application.dto.request.LoginRequest;
import com.colegio.gestionescolar.modules.application.dto.request.RefreshTokenRequest;
import com.colegio.gestionescolar.modules.application.dto.response.AuthResponse;
import com.colegio.gestionescolar.modules.application.dto.response.TokenResponse;
import com.colegio.gestionescolar.modules.application.dto.response.UserResponse;
import com.colegio.gestionescolar.modules.application.mapper.AuthMapper;
import com.colegio.gestionescolar.modules.application.mapper.SessionMapper;
import com.colegio.gestionescolar.modules.application.mapper.UserMapper;
import com.colegio.gestionescolar.modules.domain.enums.StateEnum;
import com.colegio.gestionescolar.modules.domain.model.Session;
import com.colegio.gestionescolar.modules.domain.model.User;
import com.colegio.gestionescolar.modules.domain.port.repository.SessionRepositoryPort;
import com.colegio.gestionescolar.modules.domain.port.repository.UserRepositoryPort;
import com.colegio.gestionescolar.modules.domain.port.usecase.AuthUseCase;
import com.colegio.gestionescolar.shared.exception.general.BusinessException;
import com.colegio.gestionescolar.shared.exception.general.ResourceNotFoundException;
import com.colegio.gestionescolar.shared.security.port.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthService implements AuthUseCase {

    private final SessionRepositoryPort sessionRepositoryPort;
    private final UserRepositoryPort userRepositoryPort;
    private final RefreshTokenPort refreshTokenService;
    private final CookiePort cookiePort;
    private final TokenProviderPort tokenProviderPort;
    private final AuthenticationPort authenticationPort;
    private final AccessTokenPort accessTokenService;
    private final SessionMapper sessionMapper;
    private final AuthMapper authMapper;
    private final UserMapper userMapper;

    @Value("${app.jwt.access-token-expiration}")
    private long accessTokenExpiration;

    @Value("${app.jwt.refresh-token-expiration}")
    private long refreshTokenExpiration;

    @Override
    public AuthResponse login(LoginRequest request, String ip, String userAgent) {

        User user = authenticationPort.authenticate(
                request.usernameOrEmail(),
                request.password()
        );

        if (!"ACTIVE".equals(user.getStatus().getName())) {
            throw new BusinessException("El usuario no se encuentra activo");
        }

        LocalDateTime now = LocalDateTime.now();

        Session session = sessionMapper.toDomain(
                user,
                userAgent,
                ip,
                now,
                refreshTokenExpiration
        );

        session = sessionRepositoryPort.save(session);

        List<String> roles = authMapper.toRoles(user);

        Long sessionId = session.getId();

        String accessToken = tokenProviderPort.generateToken(
                user.getId(),
                roles,
                sessionId
        );

        accessTokenService.save(
                sessionId,
                accessToken,
                accessTokenExpiration
        );

        String refreshToken = refreshTokenService.generate(sessionId);

        cookiePort.saveJwt(accessToken);
        cookiePort.saveRefreshToken(refreshToken);

        TokenResponse tokens = authMapper.toTokenResponse(
                accessToken,
                refreshToken,
                accessTokenExpiration
        );

        return authMapper.toAuthResponse(user, tokens);
    }


    @Override
    public TokenResponse refresh(String currentRefreshToken) {

        Long sessionId = refreshTokenService.extractSessionId(currentRefreshToken);

        Session session = findSessionById(sessionId);

        LocalDateTime now = LocalDateTime.now();

        if (session.getStatus() != StateEnum.ACTIVE
                || !session.getExpiresAt().isAfter(now)) {

            refreshTokenService.revoke(sessionId);
            accessTokenService.revoke(sessionId);

            throw new BusinessException("La sesión ha expirado o fue revocada");
        }

        User user = session.getUser();

        if (!"ACTIVE".equals(user.getStatus().getName())) {

            refreshTokenService.revoke(sessionId);
            accessTokenService.revoke(sessionId);

            throw new BusinessException("El usuario no se encuentra activo");
        }

        String newRefreshToken = refreshTokenService.rotate(
                sessionId,
                currentRefreshToken
        );

        List<String> roles = authMapper.toRoles(user);

        String newAccessToken = tokenProviderPort.generateToken(
                user.getId(),
                roles,
                sessionId
        );

        accessTokenService.save(
                sessionId,
                newAccessToken,
                accessTokenExpiration
        );

        cookiePort.saveJwt(newAccessToken);
        cookiePort.saveRefreshToken(newRefreshToken);

        session.setLastActivity(now);

        session.setExpiresAt(
                now.plusNanos(refreshTokenExpiration * 1_000_000)
        );

        sessionRepositoryPort.save(session);

        return authMapper.toTokenResponse(
                newAccessToken,
                newRefreshToken,
                accessTokenExpiration
        );
    }


    @Override
    public void logout(Long sessionId) {

        Session session = findSessionById(sessionId);

        if (session.getStatus() == StateEnum.ACTIVE) {

            session.setStatus(StateEnum.REVOKED);
            session.setRevokedAt(LocalDateTime.now());

            sessionRepositoryPort.save(session);
        }

        cookiePort.deleteJwt();
        cookiePort.deleteRefreshToken();

        refreshTokenService.revoke(sessionId);
        accessTokenService.revoke(sessionId);
    }

    @Override
    public UserResponse profile(String username) {
        User user = findUser(username);

        return userMapper.toResponse(user);
    }

    private Session findSessionById(Long sessionId) {
        return sessionRepositoryPort.findById(sessionId)
                .orElseThrow(() -> new BusinessException("La sesión no existe"));
    }

    private User findUser(String login) {
        return userRepositoryPort.findByUsername(login)
                .orElseGet(() ->
                        userRepositoryPort.findByEmail(login)
                                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado")));
    }

}
