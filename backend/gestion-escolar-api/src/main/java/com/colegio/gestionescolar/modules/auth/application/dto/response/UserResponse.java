package com.colegio.gestionescolar.modules.auth.application.dto.response;

import java.time.LocalDateTime;
import java.util.Set;

public record UserResponse(

        Long id,

        String name,

        String username,

        String email,

        String status,

        Set<String> roles,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {}