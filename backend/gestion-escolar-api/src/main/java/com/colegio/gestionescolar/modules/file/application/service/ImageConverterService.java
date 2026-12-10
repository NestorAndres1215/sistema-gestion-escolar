package com.colegio.gestionescolar.modules.file.application.service;

import com.colegio.gestionescolar.modules.file.application.dto.response.WebpConversionResponse;
import com.colegio.gestionescolar.modules.file.domain.port.usecase.ImageConverterUseCase;
import com.colegio.gestionescolar.shared.file.port.ImageConverterPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class ImageConverterService implements ImageConverterUseCase {

    private final ImageConverterPort imageConverterPort;

    /** Convierte una imagen a formato WebP. */
    @Override
    public WebpConversionResponse convertToWebp(MultipartFile file, Integer quality) {

        byte[] convertedImage = imageConverterPort.convertToWebp(file, quality);

        String fileName = file.getOriginalFilename();

        fileName = (fileName == null || fileName.isBlank() ? "image" : fileName)
                .replaceFirst("(?i)\\.(jpg|jpeg|png|jfif)$", "") + ".webp";

        return new WebpConversionResponse(convertedImage, fileName);
    }
}