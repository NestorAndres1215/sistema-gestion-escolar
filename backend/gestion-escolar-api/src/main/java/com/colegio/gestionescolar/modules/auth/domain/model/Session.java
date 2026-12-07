package com.colegio.gestionescolar.modules.auth.domain.model;

import com.colegio.gestionescolar.modules.auth.domain.enums.StateEnum;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Session {

    private Long id;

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
