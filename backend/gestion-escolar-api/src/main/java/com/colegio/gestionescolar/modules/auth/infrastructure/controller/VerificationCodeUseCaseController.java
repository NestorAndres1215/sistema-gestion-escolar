package com.colegio.gestionescolar.modules.auth.infrastructure.controller;

import com.colegio.gestionescolar.modules.auth.domain.port.usecase.VerificationCodeUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/verification")
@RequiredArgsConstructor
public class VerificationCodeUseCaseController {

    private final VerificationCodeUseCase verificationCodeUseCase;

    @PostMapping("/email/{username}")
    public ResponseEntity<String> passwordRecoveryVerification(
            @PathVariable String username
    ) {
        return ResponseEntity.ok(
                verificationCodeUseCase.passwordRecoveryVerification(username)
        );
    }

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