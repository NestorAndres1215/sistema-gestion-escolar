package com.colegio.gestionescolar.modules.file.infrastructure.controller;

import com.colegio.gestionescolar.modules.file.application.dto.request.FileDownloadRequest;
import com.colegio.gestionescolar.modules.file.domain.port.usecase.FileUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

@RestController
@RequestMapping("/files")
@RequiredArgsConstructor
public class FileController {

    private final FileUseCase fileUseCase;

    /** Ver archivo. */
    @GetMapping("/preview")
    public ResponseEntity<InputStreamResource> preview(
            @Valid @ModelAttribute FileDownloadRequest request
    ) {
        InputStream inputStream = fileUseCase.getFile(request);

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType("image/jpeg"))
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline")
                .body(new InputStreamResource(inputStream));
    }

    /** Descargar archivo. */
    @GetMapping("/download")
    public ResponseEntity<InputStreamResource> download(
            @Valid @ModelAttribute FileDownloadRequest request
    ) {
        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + request.fileName() + "\""
                )
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(new InputStreamResource(fileUseCase.getFile(request)));
    }

    /** Subir imagen. */
    @PostMapping(
            value = "/upload-image",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<String> uploadImage(
            @RequestParam("storageKey") String storageKey,
            @RequestParam("fileName") String fileName,
            @RequestPart("file") MultipartFile file
    ) {
        fileUseCase.uploadImage(storageKey, fileName, file);

        return ResponseEntity.ok("Imagen subida correctamente");
    }

    /** Actualizar imagen. */
    @PutMapping(
            value = "/update-image",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<String> updateImage(
            @RequestParam("storageKey") String storageKey,
            @RequestParam("fileName") String fileName,
            @RequestPart("file") MultipartFile file
    ) {
        fileUseCase.updateImage(storageKey, fileName, file);

        return ResponseEntity.ok("Imagen actualizada correctamente");
    }

    /** Eliminar archivo. */
    @DeleteMapping
    public ResponseEntity<Void> delete(
            @RequestParam String storageKey
    ) {
        fileUseCase.deleteFile(storageKey);

        return ResponseEntity.noContent().build();
    }
}