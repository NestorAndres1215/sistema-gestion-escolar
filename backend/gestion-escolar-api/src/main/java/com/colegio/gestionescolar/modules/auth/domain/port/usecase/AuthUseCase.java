
package com.colegio.gestionescolar.modules.auth.domain.port.usecase;

import com.colegio.gestionescolar.modules.auth.application.dto.request.LoginRequest;
import com.colegio.gestionescolar.modules.auth.application.dto.response.AuthResponse;
import com.colegio.gestionescolar.modules.auth.application.dto.response.TokenResponse;
import com.colegio.gestionescolar.modules.auth.application.dto.response.UserResponse;

public interface AuthUseCase {

    AuthResponse login(
            LoginRequest request,
            String ip,
            String userAgent
    );

    TokenResponse refresh(String refreshToken);

    void logout(Long sessionId);

    UserResponse profile(String username);
}
