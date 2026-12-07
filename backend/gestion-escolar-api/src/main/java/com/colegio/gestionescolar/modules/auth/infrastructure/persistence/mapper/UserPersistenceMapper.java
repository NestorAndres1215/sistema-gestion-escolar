package com.colegio.gestionescolar.modules.auth.infrastructure.persistence.mapper;

import com.colegio.gestionescolar.modules.auth.domain.model.User;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.entity.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class UserPersistenceMapper {

    private final RolePersistenceMapper rolePersistenceMapper ;

    private final UserStatusPersistenceMapper userStatusPersistenceMapper;

    public User toDomain(UserEntity entity) {
        if (entity == null) {
            return null;
        }

        return User.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .email(entity.getEmail())
                .password(entity.getPassword())
                .status(userStatusPersistenceMapper.toDomain(entity.getStatus()))
                .roles(entity.getRoles() != null
                        ? entity.getRoles().stream()
                        .map(rolePersistenceMapper::toDomain)
                        .collect(Collectors.toSet())
                        : new HashSet<>())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public UserEntity toEntity(User domain) {
        if (domain == null) {
            return null;
        }

        return UserEntity.builder()
                .id(domain.getId())
                .username(domain.getUsername())
                .email(domain.getEmail())
                .password(domain.getPassword())
                .status(userStatusPersistenceMapper.toEntity(domain.getStatus()))
                .roles(domain.getRoles() != null
                        ? domain.getRoles().stream()
                        .map(rolePersistenceMapper::toEntity)
                        .collect(Collectors.toSet())
                        : new HashSet<>())
                .createdAt(domain.getCreatedAt())
                .updatedAt(domain.getUpdatedAt())
                .build();
    }
}