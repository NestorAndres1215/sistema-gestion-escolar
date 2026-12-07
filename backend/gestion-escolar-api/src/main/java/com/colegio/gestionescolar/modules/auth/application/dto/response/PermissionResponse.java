package com.colegio.gestionescolar.modules.application.dto.response;

public record PermissionResponse(

        Long id,

        String name,

        String description,

        String module

) {}