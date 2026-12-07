package com.colegio.gestionescolar.modules.application.dto.response;


public record AuthResponse(

        UserResponse usuario,

        TokenResponse tokenResponse

) {}