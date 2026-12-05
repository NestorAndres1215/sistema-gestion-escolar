package com.colegio.gestionescolar.shared.exception.dto;

import java.time.Instant;

public record ErrorResponse(
        String error,
        String message,
        Instant timestamp,
        int status,
        String traceId
) {
}