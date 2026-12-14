package com.colegio.gestionescolar.modules.file.application.dto.request;

import jakarta.validation.constraints.NotBlank;

public record FileDownloadRequest(

        @NotBlank(message = "La clave del archivo es obligatoria")
        String storageKey,

        String fileName

) {
}