
package com.colegio.gestionescolar.shared.cache.adapter;

import com.colegio.gestionescolar.shared.cache.port.RedisPort;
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
public class RedisService implements RedisPort {

    private final StringRedisTemplate redisTemplate;

    private final ObjectMapper objectMapper;

    @Override
    public void save(String key, Object value, Duration expiration) {

        try {
            String json = objectMapper.writeValueAsString(value);

            redisTemplate.opsForValue().set(key, json, expiration);

        } catch (JsonProcessingException exception) {
            throw new IllegalStateException(
                    "No se pudo serializar la información para Redis",
                    exception
            );
        }
    }

    @Override
    public <T> T find(String key, Class<T> type) {

        String json = redisTemplate.opsForValue().get(key);

        if (json == null) {
            return null;
        }

        try {
            return objectMapper.readValue(json, type);

        } catch (JsonProcessingException exception) {
            throw new IllegalStateException(
                    "No se pudo deserializar la información de Redis",
                    exception
            );
        }
    }

    @Override
    public void saveList(
            String key,
            List<?> values,
            Duration expiration
    ) {
        save(key, values, expiration);
    }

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
            throw new IllegalStateException(
                    "No se pudo deserializar la lista almacenada en Redis",
                    exception
            );
        }
    }

    @Override
    public void saveString(
            String key,
            String value,
            Duration expiration
    ) {
        redisTemplate.opsForValue().set(key, value, expiration);
    }

    @Override
    public String findString(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    @Override
    public void delete(String key) {
        redisTemplate.delete(key);
    }

    @Override
    public boolean exists(String key) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }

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
}
