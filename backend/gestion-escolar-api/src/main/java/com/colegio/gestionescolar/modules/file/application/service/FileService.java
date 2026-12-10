package com.colegio.gestionescolar.modules.file.application.service;

import com.colegio.gestionescolar.modules.file.application.dto.request.FileDownloadRequest;
import com.colegio.gestionescolar.modules.file.application.dto.response.WebpConversionResponse;
import com.colegio.gestionescolar.modules.file.domain.port.usecase.FileUseCase;
import com.colegio.gestionescolar.modules.file.domain.port.usecase.ImageConverterUseCase;
import com.colegio.gestionescolar.shared.exception.file.FileStorageException;
import com.colegio.gestionescolar.shared.file.port.StoragePort;
import com.colegio.gestionescolar.shared.file.validator.ImageFormatValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

@Service
@Transactional
@RequiredArgsConstructor
public class FileService implements FileUseCase {

    private final StoragePort storagePort;
    private final ImageConverterUseCase imageConverterUseCase;
    private final ImageFormatValidator imageFormatValidator;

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

    /** Sube un archivo y lo convierte a WebP si es una imagen compatible. */
    @Override
    public void uploadImage(String storageKey, String fileName, MultipartFile file) {

        if (imageFormatValidator.validate(file)) {

            WebpConversionResponse response =
                    imageConverterUseCase.convertToWebp(file, 80);

            byte[] convertedImage = response.convertedImage();


            storagePort.upload(
                    storageKey,
                    new ByteArrayInputStream(convertedImage),
                    convertedImage.length,
                    "image/webp"
            );

            return;
        }

        try (InputStream inputStream = file.getInputStream()) {

            storagePort.upload(
                    storageKey,
                    inputStream,
                    file.getSize(),
                    file.getContentType()
            );

        } catch (IOException exception) {

            throw new FileStorageException(
                    "No se pudo subir el archivo: " + fileName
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