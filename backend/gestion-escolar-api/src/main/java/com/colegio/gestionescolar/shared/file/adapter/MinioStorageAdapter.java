
package com.colegio.gestionescolar.shared.file.adapter;

import com.colegio.gestionescolar.shared.exception.file.FileStorageException;
import com.colegio.gestionescolar.shared.exception.general.BusinessException;
import com.colegio.gestionescolar.shared.file.config.MinioProperties;
import com.colegio.gestionescolar.shared.file.port.StoragePort;
import io.minio.GetObjectArgs;
import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.RemoveObjectArgs;
import io.minio.StatObjectArgs;
import io.minio.errors.ErrorResponseException;
import io.minio.http.Method;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.time.Duration;

@Component
@RequiredArgsConstructor
public class MinioStorageAdapter implements StoragePort {

    private final MinioClient minioClient;
    private final MinioProperties minioProperties;

    /** Sube un archivo a MinIO. */
    @Override
    public void upload(String objectKey, InputStream inputStream, long size, String contentType) {
        try {
            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(minioProperties.bucketName())
                            .object(objectKey)
                            .stream(inputStream, size, -1)
                            .contentType(contentType)
                            .build()
            );

        } catch (Exception exception) {
            throw new FileStorageException("No se pudo subir el archivo al almacenamiento");
        }
    }

    /* Obtiene un archivo de MinIO. */
    @Override
    public InputStream getObject(String objectKey) {
        try {
            return minioClient.getObject(
                    GetObjectArgs.builder()
                            .bucket(minioProperties.bucketName())
                            .object(objectKey)
                            .build()
            );

        } catch (Exception exception) {
            throw new FileStorageException("No se pudo obtener el archivo del almacenamiento");
        }
    }

    /** Elimina un archivo de MinIO. */

    @Override
    public void delete(String objectKey) {
        try {
            minioClient.removeObject(
                    RemoveObjectArgs.builder()
                            .bucket(minioProperties.bucketName())
                            .object(objectKey)
                            .build()
            );

        } catch (Exception exception) {
            throw new FileStorageException("No se pudo eliminar el archivo del almacenamiento");
        }
    }

    /** Verifica si un archivo existe en MinIO. */
    @Override
    public boolean exists(String objectKey) {
        try {
            minioClient.statObject(
                    StatObjectArgs.builder()
                            .bucket(minioProperties.bucketName())
                            .object(objectKey)
                            .build()
            );

            return true;

        } catch (ErrorResponseException exception) {

            if ("NoSuchKey".equals(exception.errorResponse().code()) || "NoSuchObject".equals(exception.errorResponse().code())) {
                return false;
            }

            throw new FileStorageException("No se pudo verificar la existencia del archivo");

        } catch (Exception exception) {
            throw new FileStorageException("No se pudo verificar la existencia del archivo"
           );
        }
    }

    /** Genera una URL temporal para acceder al archivo. */
    @Override
    public String getPresignedUrl(String objectKey, Duration expiration) {

        if (expiration == null
                || expiration.isZero()
                || expiration.isNegative()
                || expiration.compareTo(Duration.ofDays(7)) > 0) {

            throw new BusinessException("El tiempo de expiración debe estar entre 1 segundo y 7 días");
        }

        try {
            return minioClient.getPresignedObjectUrl(
                    GetPresignedObjectUrlArgs.builder()
                            .method(Method.GET)
                            .bucket(minioProperties.bucketName())
                            .object(objectKey)
                            .expiry((int) expiration.getSeconds())
                            .build()
            );

        } catch (Exception exception) {
            throw new FileStorageException("No se pudo generar el enlace temporal del archivo");
        }
    }
}
