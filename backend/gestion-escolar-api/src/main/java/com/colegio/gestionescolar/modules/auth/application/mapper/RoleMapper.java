package com.colegio.gestionescolar.modules.auth.application.mapper;

import com.colegio.gestionescolar.modules.auth.application.dto.request.RoleRequest;
import com.colegio.gestionescolar.modules.auth.application.dto.response.RoleResponse;
import com.colegio.gestionescolar.modules.auth.domain.model.Permission;
import com.colegio.gestionescolar.modules.auth.domain.model.Role;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class RoleMapper {

    public RoleResponse toResponse(Role role) {
        if (role == null) {
            return null;
        }

        return new RoleResponse(
                role.getId(),
                role.getName(),
                role.getDescription(),
                role.getActive(),
                role.getPermissions()
                        .stream()
                        .map(Permission::getName)
                        .collect(Collectors.toSet())
        );
    }

    public void updateDomain(RoleRequest request, Role role) {
        if (request == null || role == null) {
            return;
        }

        role.setName(request.name());
        role.setDescription(request.description());
    }

    public Role toDomain(RoleRequest request) {
        if (request == null) {
            return null;
        }

        return Role.builder()
                .name(request.name())
                .description(request.description())
                .build();
    }
}