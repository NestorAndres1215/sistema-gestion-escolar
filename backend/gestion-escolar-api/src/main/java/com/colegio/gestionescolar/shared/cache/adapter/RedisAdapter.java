
package com.colegio.gestionescolar.shared.cache.adapter;

import com.colegio.gestionescolar.shared.cache.port.RedisPort;
import com.colegio.gestionescolar.shared.exception.general.InternalServerException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RedisAdapter implements RedisPort {

    private final StringRedisTemplate redisTemplate;

    private final ObjectMapper objectMapper;


    /* Guarda un objeto. */
    @Override
    public void save(String key, Object value, Duration expiration) {

        try {
            String json = objectMapper.writeValueAsString(value);

            redisTemplate.opsForValue().set(key, json, expiration);

        } catch (JsonProcessingException exception) {
            throw new InternalServerException("No se pudo serializar la información para Redis");
        }
    }

    /* Recupera un objeto por tipo. */
    @Override
    public <T> T find(String key, Class<T> type) {

        String json = redisTemplate.opsForValue().get(key);

        if (json == null) {
            return null;
        }

        try {
            return objectMapper.readValue(json, type);

        } catch (JsonProcessingException exception) {
            throw new InternalServerException("No se pudo deserializer la información de Redis");
        }
    }

    /* Guarda una lista. */
    @Override
    public void saveList(String key, List<?> values, Duration expiration) {
        save(key, values, expiration);
    }

    /* Recupera una lista por tipo. */
    @Override
    public <T> List<T> findList(String key, Class<T> elementType) {

        String json = redisTemplate.opsForValue().get(key);

        if (json == null) {
            return null;
        }

        try {
            JavaType listType = objectMapper.getTypeFactory()
                    .constructCollectionType(List.class, elementType);

            return objectMapper.readValue(json, listType);

        } catch (JsonProcessingException exception) {
            throw new InternalServerException("No se pudo deserializer la lista almacenada en Redis");
        }
    }

    /* Guarda una cadena de texto. */
    @Override
    public void saveString(
            String key,
            String value,
            Duration expiration
    ) {
        redisTemplate.opsForValue().set(key, value, expiration);
    }

    /* Recupera una cadena de texto. */
    @Override
    public String findString(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    /* Elimina una clave. */
    @Override
    public void delete(String key) {
        redisTemplate.delete(key);
    }

    /* Verifica si existe una clave. */
    @Override
    public boolean exists(String key) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }

    /* Reemplaza un valor si coincide con el actual. */
    @Override
    public boolean replaceIfEquals(
            String key,
            String expectedValue,
            String newValue,
            Duration expiration
    ) {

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

        Long result = redisTemplate.execute(
                redisScript,
                List.of(key),
                expectedValue,
                newValue,
                String.valueOf(expiration.toMillis())
        );

        return Long.valueOf(1).equals(result);
    }

    /* Incrementa un contador y establece su tiempo de expiración si es nuevo. */
    @Override
    public Long increment(String key, Duration expiration) {

        Long count = redisTemplate.opsForValue().increment(key);

        if (count != null && count == 1) {
            redisTemplate.expire(key, expiration);
        }

        return count;
    }
}
