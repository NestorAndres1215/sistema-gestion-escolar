
package com.colegio.gestionescolar.modules.auth.application.service;

import com.colegio.gestionescolar.modules.auth.application.dto.request.LoginRequest;
import com.colegio.gestionescolar.modules.auth.application.dto.response.AuthResponse;
import com.colegio.gestionescolar.modules.auth.application.dto.response.TokenResponse;
import com.colegio.gestionescolar.modules.auth.application.dto.response.UserResponse;
import com.colegio.gestionescolar.modules.auth.application.mapper.AuthMapper;
import com.colegio.gestionescolar.modules.auth.application.mapper.SessionMapper;
import com.colegio.gestionescolar.modules.auth.application.mapper.UserMapper;
import com.colegio.gestionescolar.shared.enums.StateEnum;
import com.colegio.gestionescolar.modules.auth.domain.model.Session;
import com.colegio.gestionescolar.modules.auth.domain.model.User;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.SessionRepositoryPort;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.UserRepositoryPort;
import com.colegio.gestionescolar.modules.auth.domain.port.usecase.AuthRateLimitUseCase;
import com.colegio.gestionescolar.modules.auth.domain.port.usecase.AuthUseCase;
import com.colegio.gestionescolar.shared.exception.general.BusinessException;
import com.colegio.gestionescolar.shared.exception.general.ResourceNotFoundException;
import com.colegio.gestionescolar.shared.http.port.CookiePort;
import com.colegio.gestionescolar.shared.security.config.JwtProperties;
import com.colegio.gestionescolar.shared.security.port.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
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

    private static final String JWT_COOKIE = "jwt";
    private static final String REFRESH_TOKEN_COOKIE = "refresh_token";
    private static final int MAX_AGE = 7 * 24 * 60 * 60;
    private final AuthRateLimitUseCase authRateLimitUseCase;

    private final JwtProperties jwtProperties;

    @Override
    public AuthResponse login(LoginRequest request, String ip, String userAgent) {

        authRateLimitUseCase.validateLoginRateLimit(request.usernameOrEmail(), ip);

        User user = authenticationPort.authenticate(
                request.usernameOrEmail(),
                request.password()
        );

        LocalDateTime now = LocalDateTime.now();

        if (!"ACTIVE".equals(user.getStatus().getName())) {
            throw new BusinessException("El usuario no se encuentra activo");
        }

        Session session = sessionMapper.toDomain(
                user,
                userAgent,
                ip,
                now,
                jwtProperties.refreshTokenExpiration()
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
                jwtProperties.accessTokenExpiration()
        );

        String refreshToken = refreshTokenService.generate(sessionId);

        cookiePort.save(JWT_COOKIE, accessToken, MAX_AGE);
        cookiePort.save(REFRESH_TOKEN_COOKIE, refreshToken, MAX_AGE);

        TokenResponse tokens = authMapper.toTokenResponse(
                accessToken,
                refreshToken,
                jwtProperties.accessTokenExpiration()
        );

        return authMapper.toAuthResponse(user, tokens);
    }


    @Override
    public TokenResponse refresh(String currentRefreshToken) {

        Long sessionId = refreshTokenService.extractSessionId(currentRefreshToken);

        Session session = findSessionById(sessionId);

        LocalDateTime now = LocalDateTime.now();

        if (session.getStatus() != StateEnum.ACTIVE || !session.getExpiresAt().isAfter(now)) {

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
                jwtProperties.accessTokenExpiration()
        );

        cookiePort.save(JWT_COOKIE, newAccessToken,MAX_AGE);
        cookiePort.save(REFRESH_TOKEN_COOKIE,newRefreshToken,MAX_AGE);

        session.setLastActivity(now);

        session.setExpiresAt(
                now.plusNanos(
                        jwtProperties.refreshTokenExpiration() * 1_000_000
                )
        );

        sessionRepositoryPort.save(session);

        return authMapper.toTokenResponse(
                newAccessToken,
                newRefreshToken,
                jwtProperties.accessTokenExpiration()
        );
    }


    @Override
    public void logout(String token) {

        Long sessionId = tokenProviderPort.extractSessionId(token);

        Session session = findSessionById(sessionId);

        if (session.getStatus() == StateEnum.ACTIVE) {

            session.setStatus(StateEnum.REVOKED);
            session.setRevokedAt(LocalDateTime.now());

            sessionRepositoryPort.save(session);
        }

        cookiePort.delete(JWT_COOKIE);
        cookiePort.delete(REFRESH_TOKEN_COOKIE);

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
