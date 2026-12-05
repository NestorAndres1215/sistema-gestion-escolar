package com.colegio.gestionescolar.shared.security;

import com.colegio.gestionescolar.shared.exception.general.UnauthorizedException;
import com.colegio.gestionescolar.shared.exception.service.ServiceUnavailableException;
import com.colegio.gestionescolar.shared.security.port.RefreshTokenPort;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Duration;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService implements RefreshTokenPort {

    private final StringRedisTemplate redisTemplate;

    private final SecureRandom secureRandom = new SecureRandom();

    @Value("${app.jwt.refresh-token-expiration}")
    private long refreshTokenExpiration;

    @Override
    public String generate(String sessionId) {

        String refreshToken = buildToken(sessionId);

        redisTemplate.opsForValue().set(
                buildKey(sessionId),
                calculateHash(refreshToken),
                Duration.ofMillis(refreshTokenExpiration)
        );

        return refreshToken;

    }

    @Override
    public String rotate(String sessionId, String currentRefreshToken) {

        String tokenSessionId = extractSessionId(currentRefreshToken);

        if (!tokenSessionId.equals(sessionId)) {
            throw new UnauthorizedException("Refresh token inválido");
        }

        String newRefreshToken = buildToken(sessionId);

        String currentHash = calculateHash(currentRefreshToken);
        String newHash = calculateHash(newRefreshToken);

        String script = """
                local actual = redis.call('GET', KEYS[1])

                if not actual then
                    return 0
                end

                if actual ~= ARGV[1] then
                    return 2
                end

                redis.call('PSETEX', KEYS[1], ARGV[3], ARGV[2])

                return 1
                """;

        DefaultRedisScript<Long> redisScript = new DefaultRedisScript<>();
        redisScript.setScriptText(script);
        redisScript.setResultType(Long.class);

        try {

            Long result = redisTemplate.execute(
                    redisScript,
                    List.of(buildKey(sessionId)),
                    currentHash,
                    newHash,
                    String.valueOf(refreshTokenExpiration)
            );

            if (Long.valueOf(1).equals(result)) {
                return newRefreshToken;
            }

            throw new UnauthorizedException("Refresh token inválido o expirado");

        } catch (DataAccessException exception) {

            throw new ServiceUnavailableException("El servicio de autenticación no está disponible temporalmente");
        }
    }

    @Override
    public String extractSessionId(String refreshToken) {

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

            UUID.fromString(sessionId);

            return sessionId;

        } catch (IllegalArgumentException exception) {

            throw new UnauthorizedException("Refresh token inválido");
        }
    }

    @Override
    public void revoke(String sessionId) {
        redisTemplate.delete(buildKey(sessionId));
    }

    private String buildToken(String sessionId) {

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

            throw new IllegalStateException("No se pudo calcular el hash del Refresh Token" );
        }
    }

    private String buildKey(String sessionId) {

        return "auth:refresh:" + sessionId;
    }
}