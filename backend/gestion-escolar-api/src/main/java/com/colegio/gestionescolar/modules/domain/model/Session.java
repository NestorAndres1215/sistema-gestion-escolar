package com.colegio.gestionescolar.modules.user.domain.model;

import com.colegio.gestionescolar.modules.user.domain.enums.StateEnum;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Session {

    private String id;

    private User user;

    private String device;

    private String ip;

    private String userAgent;

    @Builder.Default
    private StateEnum status = StateEnum.ACTIVE;

    private LocalDateTime createdAt;

    private LocalDateTime expiresAt;

    private LocalDateTime lastActivity;

    private LocalDateTime revokedAt;
}
