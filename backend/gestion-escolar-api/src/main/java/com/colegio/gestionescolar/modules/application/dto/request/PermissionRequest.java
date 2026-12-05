package com.colegio.gestionescolar.modules.infrastructure.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PermissionRequest(

        @NotBlank(message = "El nombre del permiso es obligatorio")
        @Size(max = 80)
        String name,

        @Size(max = 150)
        String description,

        @NotBlank(message = "El módulo es obligatorio")
        @Size(max = 50)
        String module

) {}