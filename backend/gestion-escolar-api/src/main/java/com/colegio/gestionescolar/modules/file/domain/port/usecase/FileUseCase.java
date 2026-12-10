package com.colegio.gestionescolar.modules.file.domain.port.usecase;

import com.colegio.gestionescolar.modules.file.application.dto.request.FileDownloadRequest;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

public interface FileUseCase {

    InputStream getFile(FileDownloadRequest request);

    void deleteFile(String storageKey);

    void uploadImage(String storageKey, String fileName, MultipartFile file);

    void updateImage(String storageKey, String fileName, MultipartFile file);
}