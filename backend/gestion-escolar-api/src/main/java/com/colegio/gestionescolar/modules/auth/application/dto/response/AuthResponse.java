package com.colegio.gestionescolar.modules.auth.application.dto.response;


public record AuthResponse(

        UserResponse usuario,

        TokenResponse tokenResponse

) {}