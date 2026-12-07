
package com.colegio.gestionescolar.modules.auth.application.mapper;

import com.colegio.gestionescolar.modules.auth.application.dto.response.SessionResponse;
import com.colegio.gestionescolar.modules.auth.domain.enums.StateEnum;
import com.colegio.gestionescolar.modules.auth.domain.model.Session;
import com.colegio.gestionescolar.modules.auth.domain.model.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class SessionMapper {

    public SessionResponse toResponse(Session session) {
        if (session == null) {
            return null;
        }

        return new SessionResponse(
                session.getId() != null ? session.getId().toString() : null,
                session.getDevice(),
                session.getIp(),
                session.getUserAgent(),
                session.getStatus(),
                session.getCreatedAt(),
                session.getExpiresAt(),
                session.getLastActivity(),
                session.getRevokedAt()
        );
    }

    public Session toDomain(
            User user,
            String userAgent,
            String ip,
            LocalDateTime now,
            long refreshTokenExpiration
    ) {

        return Session.builder()
                .user(user)
                .device(userAgent)
                .ip(ip)
                .userAgent(userAgent)
                .status(StateEnum.ACTIVE)
                .createdAt(now)
                .expiresAt(now.plusNanos(refreshTokenExpiration * 1_000_000))
                .lastActivity(now)
                .build();
    }
}
