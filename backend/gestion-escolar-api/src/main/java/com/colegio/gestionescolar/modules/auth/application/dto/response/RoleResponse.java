package com.colegio.gestionescolar.modules.auth.application.dto.response;

import com.colegio.gestionescolar.shared.enums.StatusEnum;

import java.util.Set;

public record RoleResponse(

        Long id,

        String nombre,

        String descripcion,

       StatusEnum status,

        Set<String> permisos
) {
}
