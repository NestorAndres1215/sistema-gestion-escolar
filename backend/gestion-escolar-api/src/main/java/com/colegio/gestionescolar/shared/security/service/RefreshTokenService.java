
package com.colegio.gestionescolar.shared.security.service;

import com.colegio.gestionescolar.shared.cache.port.RedisPort;
import com.colegio.gestionescolar.shared.exception.general.InternalServerException;
import com.colegio.gestionescolar.shared.exception.general.UnauthorizedException;

import com.colegio.gestionescolar.shared.security.config.JwtProperties;
import com.colegio.gestionescolar.shared.security.port.RefreshTokenPort;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Duration;
import java.util.Base64;

@Service
@RequiredArgsConstructor
public class RefreshTokenService implements RefreshTokenPort {

    private final RedisPort redisPort;

    private final SecureRandom secureRandom = new SecureRandom();

    private final JwtProperties jwtProperties;

    @Override
    public String generate(Long sessionId) {

        String refreshToken = buildToken(sessionId);

        redisPort.saveString(
                buildKey(sessionId),
                calculateHash(refreshToken),
                Duration.ofMillis(jwtProperties.refreshTokenExpiration())
        );

        return refreshToken;
    }

    @Override
    public String rotate(Long sessionId, String currentRefreshToken) {

        Long tokenSessionId = extractSessionId(currentRefreshToken);

        if (!tokenSessionId.equals(sessionId)) {
            throw new UnauthorizedException("Refresh token inválido");
        }

        String newRefreshToken = buildToken(sessionId);

        boolean rotated = redisPort.replaceIfEquals(
                buildKey(sessionId),
                calculateHash(currentRefreshToken),
                calculateHash(newRefreshToken),
                Duration.ofMillis(jwtProperties.refreshTokenExpiration())
        );

        if (!rotated) {
            throw new UnauthorizedException("Refresh token inválido o expirado");
        }

        return newRefreshToken;
    }

    @Override
    public Long extractSessionId(String refreshToken) {

        if (refreshToken == null || refreshToken.isBlank()) {
            throw new UnauthorizedException("Refresh token inválido");
        }

        int separator = refreshToken.indexOf('.');

        if (separator <= 0
                || separator != refreshToken.lastIndexOf('.')
                || separator == refreshToken.length() - 1) {

            throw new UnauthorizedException("Refresh token inválido");
        }

        String sessionId = refreshToken.substring(0, separator);

        try {
            return Long.parseLong(sessionId);

        } catch (NumberFormatException exception) {
            throw new UnauthorizedException("Refresh token inválido");
        }
    }

    @Override
    public void revoke(Long sessionId) {
        redisPort.delete(buildKey(sessionId));
    }

    private String buildToken(Long sessionId) {

        byte[] bytes = new byte[64];

        secureRandom.nextBytes(bytes);

        String secret = Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);

        return sessionId + "." + secret;
    }

    private String calculateHash(String token) {

        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(
                    token.getBytes(StandardCharsets.UTF_8)
            );

            return Base64.getEncoder().encodeToString(hash);

        } catch (NoSuchAlgorithmException exception) {
            throw new InternalServerException("No se pudo calcular el hash del Refresh Token");
        }
    }

    private String buildKey(Long sessionId) {
        return "auth:refresh:" + sessionId;
    }
}
