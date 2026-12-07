package com.colegio.gestionescolar.modules.auth.application.mapper;

import com.colegio.gestionescolar.modules.auth.application.dto.request.PermissionRequest;
import com.colegio.gestionescolar.modules.auth.application.dto.response.PermissionResponse;
import com.colegio.gestionescolar.modules.auth.domain.model.Permission;
import org.springframework.stereotype.Component;

@Component
public class PermissionMapper {

    public PermissionResponse toResponse(Permission permission) {
        if (permission == null) {
            return null;
        }

        return new PermissionResponse(
                permission.getId(),
                permission.getName(),
                permission.getDescription(),
                permission.getModule()
        );
    }

    public Permission toDomain(PermissionRequest request) {
        if (request == null) {
            return null;
        }

        return Permission.builder()
                .name(request.name())
                .description(request.description())
                .module(request.module())
                .build();
    }

    public void updateDomain(PermissionRequest request, Permission permission) {
        if (request == null || permission == null) {
            return;
        }

        permission.setName(request.name());
        permission.setDescription(request.description());
        permission.setModule(request.module());
    }
}