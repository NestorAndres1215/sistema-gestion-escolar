package com.colegio.gestionescolar.modules.audit.infrastructure.persistence.mapper;

import com.colegio.gestionescolar.modules.audit.domain.model.UserActivity;
import com.colegio.gestionescolar.modules.audit.infrastructure.persistence.entity.UserActivityEntity;
import org.springframework.stereotype.Component;

@Component
public class UserActivityPersistenceMapper {

    public UserActivity toDomain(UserActivityEntity entity) {
        return UserActivity.builder()
                .id(entity.getId())
                .action(entity.getAction())
                .module(entity.getModule())
                .detail(entity.getDetail())
                .createdAt(entity.getCreatedAt())
                .status(entity.getStatus())
                .user(entity.getUser())
                .build();
    }

    public UserActivityEntity toEntity(UserActivity model) {
        return UserActivityEntity.builder()
                .id(model.getId())
                .action(model.getAction())
                .module(model.getModule())
                .detail(model.getDetail())
                .createdAt(model.getCreatedAt())
                .status(model.getStatus())
                .user(model.getUser())
                .build();
    }
}