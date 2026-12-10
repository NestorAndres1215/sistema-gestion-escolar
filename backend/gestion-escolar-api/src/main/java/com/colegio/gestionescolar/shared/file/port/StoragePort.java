package com.colegio.gestionescolar.shared.file.port;

import java.io.InputStream;
import java.time.Duration;

public interface StoragePort {

    void upload(String objectKey, InputStream inputStream, long size, String contentType);

    InputStream getObject(String objectKey);

    void delete(String objectKey);

    boolean exists(String objectKey);

    String getPresignedUrl(String objectKey, Duration expiration);
}