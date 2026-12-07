package com.colegio.gestionescolar.modules.auth.infrastructure.persistence.mapper;

import com.colegio.gestionescolar.modules.auth.domain.model.Session;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.entity.SessionEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SessionPersistenceMapper {

    private final UserPersistenceMapper userPersistenceMapper;

    public Session toDomain(SessionEntity entity) {
        if (entity == null) {
            return null;
        }

        return Session.builder()
                .id(entity.getId())
                .user(userPersistenceMapper.toDomain(entity.getUser()))
                .device(entity.getDevice())
                .ip(entity.getIp())
                .userAgent(entity.getUserAgent())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt())
                .expiresAt(entity.getExpiresAt())
                .lastActivity(entity.getLastActivity())
                .revokedAt(entity.getRevokedAt())
                .build();
    }

    public SessionEntity toEntity(Session domain) {
        if (domain == null) {
            return null;
        }

        return SessionEntity.builder()
                .id(domain.getId())
                .user(userPersistenceMapper.toEntity(domain.getUser()))
                .device(domain.getDevice())
                .ip(domain.getIp())
                .userAgent(domain.getUserAgent())
                .status(domain.getStatus())
                .createdAt(domain.getCreatedAt())
                .expiresAt(domain.getExpiresAt())
                .lastActivity(domain.getLastActivity())
                .revokedAt(domain.getRevokedAt())
                .build();
    }
}