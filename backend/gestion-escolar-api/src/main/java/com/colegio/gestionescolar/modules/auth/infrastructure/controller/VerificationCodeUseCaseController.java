package com.colegio.gestionescolar.modules.auth.infrastructure.controller;

import com.colegio.gestionescolar.modules.auth.domain.port.usecase.VerificationCodeUseCase;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/verification")
@RequiredArgsConstructor
public class VerificationCodeUseCaseController {

    private final VerificationCodeUseCase verificationCodeUseCase;

    @Operation(summary = "Enviar código de recuperación al correo")
    @PostMapping("/email/{username}")
    public ResponseEntity<String> passwordRecoveryVerification(
            @PathVariable String username
    ) {
        return ResponseEntity.ok(
                verificationCodeUseCase.passwordRecoveryVerification(username)
        );
    }

    @Operation(summary = "Verificar código de recuperación")
    @PostMapping("/code/{username}/{verificationCode}")
    public ResponseEntity<Boolean> verificationCode(
            @PathVariable String username,
            @PathVariable String verificationCode
    ) {
        return ResponseEntity.ok(
                verificationCodeUseCase.verificationCode(username, verificationCode)
        );
    }
}