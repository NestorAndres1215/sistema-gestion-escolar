
package com.colegio.gestionescolar.shared.config;

import io.minio.BucketExistsArgs;
import io.minio.MinioClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;
import org.springframework.data.redis.connection.RedisConnection;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ApplicationStartupListener {

    private final RedisConnectionFactory redisConnectionFactory;
    private final JdbcTemplate jdbcTemplate;
    private final Environment environment;
    private final MinioClient minioClient;

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady(ApplicationReadyEvent event) {

        String port = environment.getProperty("server.port", "8080");

        log.info("================================================");
        log.info(" SISTEMA DE GESTIÓN ESCOLAR");
        log.info("================================================");
        log.info(" Spring Boot iniciado correctamente");
        log.info(" Puerto del servidor: {}", port);

        checkRedis();
        checkMySQL();
        checkMinio();

        log.info("================================================");
    }

    private void checkRedis() {

        try (RedisConnection connection =
                     redisConnectionFactory.getConnection()) {

            String response = connection.ping();

            if ("PONG".equalsIgnoreCase(response)) {
                log.info(" Redis: CONECTADO correctamente");
            } else {
                log.warn(" Redis: RESPUESTA INESPERADA ({})", response);
            }

        } catch (Exception exception) {
            log.warn(" Redis: SERVIDOR APAGADO O NO DISPONIBLE - {}",
                    exception.getMessage());
        }
    }

    private void checkMySQL() {

        try {
            jdbcTemplate.execute("SELECT 1");

            log.info(" MySQL: CONECTADO correctamente");

        } catch (Exception exception) {
            log.warn(" MySQL: SERVIDOR APAGADO O NO DISPONIBLE - {}",
                    exception.getMessage());
        }
    }

    private void checkMinio() {

        try {
            String bucketName = environment.getRequiredProperty("minio.bucket-name");

            boolean exists = minioClient.bucketExists(
                    BucketExistsArgs.builder()
                            .bucket(bucketName)
                            .build()
            );

            if (exists) {
                log.info(" MinIO: CONECTADO correctamente");
            } else {
                log.warn(" MinIO: CONECTADO, PERO EL BUCKET '{}' NO EXISTE",
                        bucketName);
            }

        } catch (Exception exception) {
            log.warn(" MinIO: SERVIDOR APAGADO O NO DISPONIBLE - {}",
                    exception.getMessage());
        }
    }
}
