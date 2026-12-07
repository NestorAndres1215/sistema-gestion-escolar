package com.colegio.gestionescolar.modules.auth.infrastructure.persistence.mapper;


import com.colegio.gestionescolar.modules.auth.domain.model.UserStatus;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.entity.UserStatusEntity;
import org.springframework.stereotype.Component;

@Component
public class UserStatusPersistenceMapper {

    public UserStatus toDomain(UserStatusEntity entity) {
        if (entity == null) {
            return null;
        }

        return UserStatus.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .build();
    }

    public UserStatusEntity toEntity(UserStatus domain) {
        if (domain == null) {
            return null;
        }

        return UserStatusEntity.builder()
                .id(domain.getId())
                .name(domain.getName())
                .description(domain.getDescription())
                .build();
    }
}