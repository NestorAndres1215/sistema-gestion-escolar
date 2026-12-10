package com.colegio.gestionescolar.modules.file.application.dto.response;

public record WebpConversionResponse(
        byte[] convertedImage,
        String fileName
) {
}