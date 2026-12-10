package com.colegio.gestionescolar.modules.file.application.service;

import com.colegio.gestionescolar.modules.file.application.dto.request.FileDownloadRequest;
import com.colegio.gestionescolar.modules.file.domain.port.usecase.FileUseCase;
import com.colegio.gestionescolar.shared.exception.file.FileStorageException;
import com.colegio.gestionescolar.shared.file.port.StoragePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;

@Service
@Transactional
@RequiredArgsConstructor
public class FileService implements FileUseCase {

    private final StoragePort storagePort;

    /** Ver archivo. */
    @Override
    public InputStream getFile(FileDownloadRequest request) {
        return storagePort.getObject(request.storageKey());
    }

    /** Eliminar archivo. */
    @Override
    public void deleteFile(String storageKey) {
        storagePort.delete(storageKey);
    }

    /** Subir imagen a MinIO. */
    @Override
    public void uploadImage(String storageKey, String fileName, MultipartFile file) {

        try (InputStream inputStream = file.getInputStream()) {

            storagePort.upload(
                    storageKey,
                    inputStream,
                    file.getSize(),
                    file.getContentType()
            );

        } catch (IOException exception) {
            throw new FileStorageException(
                    "No se pudo subir la imagen: " + fileName
            );
        }
    }

    /** Actualizar imagen en MinIO. */

    @Override
    public void updateImage(String storageKey, String fileName, MultipartFile file) {

        if (storagePort.exists(storageKey)) {
            storagePort.delete(storageKey);
        }

        uploadImage(storageKey, fileName, file);
    }
}