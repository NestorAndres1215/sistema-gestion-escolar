
package com.colegio.gestionescolar.modules.auth.infrastructure.persistence.mapper;

import com.colegio.gestionescolar.modules.auth.domain.model.Role;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.entity.RoleEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class RolePersistenceMapper {

    private final PermissionPersistenceMapper permissionPersistenceMapper;

    public Role toDomain(RoleEntity entity) {
        if (entity == null) {
            return null;
        }

        return Role.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .active(entity.getActive())
                .permissions(entity.getPermissions() != null
                        ? entity.getPermissions().stream()
                        .map(permissionPersistenceMapper::toDomain)
                        .collect(Collectors.toSet())
                        : new HashSet<>())
                .build();
    }

    public RoleEntity toEntity(Role domain) {
        if (domain == null) {
            return null;
        }

        return RoleEntity.builder()
                .id(domain.getId())
                .name(domain.getName())
                .description(domain.getDescription())
                .active(domain.getActive())
                .permissions(domain.getPermissions() != null
                        ? domain.getPermissions().stream()
                        .map(permissionPersistenceMapper::toEntity)
                        .collect(Collectors.toSet())
                        : new HashSet<>())
                .build();
    }
}
