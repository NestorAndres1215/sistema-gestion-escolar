package com.colegio.gestionescolar.shared.cache.port;

import java.time.Duration;

public interface RateLimitPort {
    boolean isAllowed(String key, int maxAttempts, Duration expiration);
}
