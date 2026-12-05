package com.colegio.gestionescolar.shared.security.handler;

import com.colegio.gestionescolar.shared.exception.dto.ErrorResponse;
import com.colegio.gestionescolar.shared.exception.dto.ErrorResponseFactory;
import com.colegio.gestionescolar.shared.security.response.JsonResponseWriter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final JsonResponseWriter jsonResponseWriter;
    private final ErrorResponseFactory errorResponseFactory;

    @Override
    public void commence(
            @NonNull HttpServletRequest request,
            HttpServletResponse response,
            @NonNull AuthenticationException authException
    ) throws IOException {

        ErrorResponse error = errorResponseFactory.create(
                "Se requiere autenticación",
                HttpStatus.FORBIDDEN
        );
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        jsonResponseWriter.write(response, error);
    }
}