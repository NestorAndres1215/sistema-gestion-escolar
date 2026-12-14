package com.colegio.gestionescolar.shared.cache.port;

import java.time.Duration;
import java.util.List;

public interface RedisPort {

    /* Guarda un objeto. */
    void save(String key, Object value, Duration expiration);

    /* Recupera un objeto por tipo. */
    <T> T find(String key, Class<T> type);

    /* Guarda una lista. */
    void saveList(String key, List<?> values, Duration expiration);

    /* Recupera una lista por tipo. */
    <T> List<T> findList(String key, Class<T> elementType);

    /* Guarda una cadena de texto. */
    void saveString(String key, String value, Duration expiration);

    /* Recupera una cadena de texto. */
    String findString(String key);

    /* Elimina una clave. */
    void delete(String key);

    /* Verifica si existe una clave. */
    boolean exists(String key);

    /* Reemplaza un valor si coincide con el actual. */
    boolean replaceIfEquals(
            String key,
            String expectedValue,
            String newValue,
            Duration expiration
    );

    /* Incrementa un contador y establece su tiempo de expiración.*/
    Long increment(String key, Duration expiration);
}