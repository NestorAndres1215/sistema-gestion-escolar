package com.colegio.gestionescolar.modules.application.dto.response;


import com.colegio.gestionescolar.modules.domain.enums.StateEnum;

import java.time.LocalDateTime;

public record SessionResponse(

        String id,

        String device,

        String ip,

        String userAgent,

        StateEnum status,

        LocalDateTime createdAt,

        LocalDateTime expiresAt,

        LocalDateTime lastActivity,

        LocalDateTime revokedAt

) {}