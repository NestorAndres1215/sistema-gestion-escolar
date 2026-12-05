package com.colegio.gestionescolar.modules.domain.port.usecase;

import com.colegio.gestionescolar.modules.application.dto.request.LoginRequest;
import com.colegio.gestionescolar.modules.application.dto.request.RefreshTokenRequest;

import com.colegio.gestionescolar.modules.application.dto.response.AuthResponse;
import com.colegio.gestionescolar.modules.application.dto.response.TokenResponse;
import com.colegio.gestionescolar.modules.application.dto.response.UserResponse;

public interface AuthUseCase {

    AuthResponse login(
            LoginRequest request,
            String ip,
            String userAgent
    );

    TokenResponse refresh(RefreshTokenRequest request);

    void logout(Long sessionId);

    UserResponse profile(String username);
}