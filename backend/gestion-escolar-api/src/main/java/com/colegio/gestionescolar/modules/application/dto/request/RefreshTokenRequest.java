package com.colegio.gestionescolar.modules.infrastructure.adapter.in.web.dto.request;

import jakarta.validation.constraints.NotBlank;

public record RefreshTokenRequest(

        @NotBlank(message = "El refresh token es obligatorio")
        String refreshToken

) {}