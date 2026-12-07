
package com.colegio.gestionescolar.modules.auth.infrastructure.controller;

import com.colegio.gestionescolar.modules.auth.application.dto.request.LoginRequest;
import com.colegio.gestionescolar.modules.auth.application.dto.response.AuthResponse;
import com.colegio.gestionescolar.modules.auth.application.dto.response.TokenResponse;
import com.colegio.gestionescolar.modules.auth.application.dto.response.UserResponse;
import com.colegio.gestionescolar.modules.auth.domain.port.usecase.AuthUseCase;
import com.colegio.gestionescolar.shared.security.port.CookiePort;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private static final String REFRESH_TOKEN_COOKIE = "refresh_token";

    private final AuthUseCase authUseCase;
    private final CookiePort cookiePort;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody LoginRequest request,
            HttpServletRequest httpRequest) {

        String ip = httpRequest.getRemoteAddr();
        String userAgent = httpRequest.getHeader("User-Agent");

        AuthResponse response = authUseCase.login(request, ip, userAgent);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/refresh")
    public ResponseEntity<TokenResponse> refresh(
            HttpServletRequest request) {

        String refreshToken = cookiePort.getValue(
                request.getCookies(),
                REFRESH_TOKEN_COOKIE
        );

        if (refreshToken == null || refreshToken.isBlank()) {
            throw new IllegalArgumentException("No se encontró el Refresh Token");
        }

        return ResponseEntity.ok(
                authUseCase.refresh(refreshToken)
        );
    }

    @PostMapping("/logout/{sessionId}")
    public ResponseEntity<Void> logout(
            @PathVariable Long sessionId) {

        authUseCase.logout(sessionId);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/profile")
    public ResponseEntity<UserResponse> profile(Authentication authentication) {

        return ResponseEntity.ok(
                authUseCase.profile(authentication.getName())
        );
    }
}
