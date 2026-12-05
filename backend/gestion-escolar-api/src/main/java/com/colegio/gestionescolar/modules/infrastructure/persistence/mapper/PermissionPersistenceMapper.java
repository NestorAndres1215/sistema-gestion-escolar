package com.colegio.gestionescolar.modules.infrastructure.persistence.mapper;

import com.colegio.gestionescolar.modules.domain.model.Permission;
import com.colegio.gestionescolar.modules.infrastructure.persistence.entity.PermissionEntity;
import org.springframework.stereotype.Component;

@Component
public class PermissionPersistenceMapper {

    public Permission toDomain(PermissionEntity entity) {
        if (entity == null) {
            return null;
        }

        return Permission.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .module(entity.getModule())
                .build();
    }

    public PermissionEntity toEntity(Permission domain) {
        if (domain == null) {
            return null;
        }

        return PermissionEntity.builder()
                .id(domain.getId())
                .name(domain.getName())
                .description(domain.getDescription())
                .module(domain.getModule())
                .build();
    }
}