package com.colegio.gestionescolar.modules.file.infrastructure.controller;

import com.colegio.gestionescolar.modules.file.domain.port.usecase.ImageConverterUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/images")
@RequiredArgsConstructor
public class ImageConverterController {

    private final ImageConverterUseCase imageConverterUseCase;

    /** Convierte una imagen a formato WebP. */
    @PostMapping(
            value = "/webp",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<byte[]> convertToWebp(
            @RequestPart("file") MultipartFile file,
            @RequestParam(defaultValue = "80") Integer quality
    ) {
        var response = imageConverterUseCase.convertToWebp(file, quality);

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType("image/webp"))
                .contentLength(response.convertedImage().length)
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.attachment()
                                .filename(response.fileName())
                                .build()
                                .toString()
                )
                .body(response.convertedImage());
    }
}