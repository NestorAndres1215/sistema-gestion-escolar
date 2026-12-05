package com.colegio.gestionescolar.modules.application.dto.response;

public record TokenResponse(

        String accessToken,

        String refreshToken,

        String tokenType,

        Long expiresIn

) {}