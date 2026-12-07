package com.colegio.gestionescolar.modules.auth.application.dto.response;

public record PermissionResponse(

        Long id,

        String name,

        String description,

        String module

) {}