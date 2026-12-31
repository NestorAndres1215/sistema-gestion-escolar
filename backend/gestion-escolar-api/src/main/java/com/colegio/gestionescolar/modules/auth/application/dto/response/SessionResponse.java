package com.colegio.gestionescolar.modules.auth.application.dto.response;


import com.colegio.gestionescolar.shared.enums.StateEnum;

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