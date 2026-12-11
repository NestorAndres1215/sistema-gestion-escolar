package com.colegio.gestionescolar.modules.auth.application.dto.response;

import java.time.LocalDateTime;

public record VerificationCodeResponse(
        Long id,
        String verificationType,
        String verificationCode,
        LocalDateTime generatedAt,
        LocalDateTime expiresAt
) { }