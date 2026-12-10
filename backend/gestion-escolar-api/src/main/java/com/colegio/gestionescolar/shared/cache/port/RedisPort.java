package com.colegio.gestionescolar.shared.cache.port;
import java.time.Duration;

public interface CachePort {

    void save(String key, Object value, Duration expiration);

    Object find(String key);

    void delete(String key);

    boolean exists(String key);
}