package com.colegio.gestionescolar.modules.audit.domain.model;

import com.colegio.gestionescolar.modules.auth.domain.enums.StateEnum;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.entity.UserEntity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserActivity {

    private Long id;
    private String action;
    private String module;
    private String detail;
    private LocalDateTime createdAt;
    private StateEnum status;
    private UserEntity user;
}
