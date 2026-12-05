package com.colegio.gestionescolar.shared.security.handler;


import com.colegio.gestionescolar.shared.exception.dto.ErrorResponse;
import com.colegio.gestionescolar.shared.exception.dto.ErrorResponseFactory;
import com.colegio.gestionescolar.shared.security.response.JsonResponseWriter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class CustomAccessDeniedHandler implements AccessDeniedHandler {

    private final JsonResponseWriter jsonResponseWriter;
    private final ErrorResponseFactory errorResponseFactory;

    @Override
    public void handle(
            @NonNull HttpServletRequest request,
            HttpServletResponse response,
            @NonNull AccessDeniedException ex
    ) throws IOException {

        ErrorResponse error = errorResponseFactory.create(
                "Acceso denegado",
                HttpStatus.FORBIDDEN
        );

        response.setStatus(HttpStatus.FORBIDDEN.value());
        jsonResponseWriter.write(response, error);
    }

}