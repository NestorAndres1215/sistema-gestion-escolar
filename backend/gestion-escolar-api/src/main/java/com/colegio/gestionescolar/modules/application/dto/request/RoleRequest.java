package com.colegio.gestionescolar.modules.infrastructure.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RoleRequest(

        @NotBlank(message = "El nombre del rol es obligatorio")
        @Size(max = 50)
        String name,

        @Size(max = 150)
        String description

) {}