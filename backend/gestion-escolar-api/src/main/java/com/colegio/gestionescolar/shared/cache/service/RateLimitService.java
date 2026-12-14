
package com.colegio.gestionescolar.shared.cache.service;

import com.colegio.gestionescolar.shared.cache.port.RateLimitPort;
import com.colegio.gestionescolar.shared.cache.port.RedisPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class RateLimitService implements RateLimitPort {

    private final RedisPort redisPort;

    /*  Registra un intento y verifica si supera el límite permitido. */
    public boolean isAllowed(String key, int maxAttempts, Duration expiration) {
        Long attempts = redisPort.increment(key, expiration);

        return attempts != null && attempts <= maxAttempts;
    }
}
