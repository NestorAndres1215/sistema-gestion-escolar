package com.colegio.gestionescolar.modules.auth.application.dto.response;

import java.util.Set;

public record RoleResponse(

        Long id,

        String nombre,

        String descripcion,

        Boolean activo,

        Set<String> permisos
) {
}
