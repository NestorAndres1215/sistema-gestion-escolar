
package com.colegio.gestionescolar.shared.security.service;

import com.colegio.gestionescolar.shared.security.port.AccessTokenPort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.Base64;

@Service
@RequiredArgsConstructor
public class AccessTokenService implements AccessTokenPort {

    private final StringRedisTemplate redisTemplate;

    @Override
    public void save(Long sessionId, String accessToken, long expirationMs) {
        redisTemplate.opsForValue().set(
                buildKey(sessionId),
                calculateHash(accessToken),
                Duration.ofMillis(expirationMs)
        );
    }

    @Override
    public boolean isValid(Long sessionId, String accessToken) {
        String storedHash = redisTemplate.opsForValue().get(buildKey(sessionId));

        if (storedHash == null) {
            return false;
        }

        return storedHash.equals(calculateHash(accessToken));
    }

    @Override
    public void revoke(Long sessionId) {
        redisTemplate.delete(buildKey(sessionId));
    }

    private String buildKey(Long sessionId) {
        return "auth:access:" + sessionId;
    }

    private String calculateHash(String token) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(
                    token.getBytes(StandardCharsets.UTF_8)
            );

            return Base64.getEncoder().encodeToString(hash);

        } catch (NoSuchAlgorithmException exception) {
            throw new IllegalStateException(
                    "No se pudo calcular el hash del Access Token",
                    exception
            );
        }
    }
}
