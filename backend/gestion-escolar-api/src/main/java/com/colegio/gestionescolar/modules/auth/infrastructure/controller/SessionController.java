package com.colegio.gestionescolar.modules.auth.infrastructure.controller;

import com.colegio.gestionescolar.modules.auth.application.dto.response.SessionResponse;
import com.colegio.gestionescolar.modules.auth.domain.port.usecase.SessionUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sessions")
@RequiredArgsConstructor
public class SessionController {

    private final SessionUseCase sessionUseCase;

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<SessionResponse>> findByUserId(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                sessionUseCase.findByUserId(userId)
        );
    }

    @GetMapping("/{sessionId}/user/{userId}")
    public ResponseEntity<SessionResponse> findById(
            @PathVariable Long sessionId,
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                sessionUseCase.findById(sessionId, userId)
        );
    }

    @PatchMapping("/{sessionId}/user/{userId}/revoke")
    public ResponseEntity<Void> revoke(
            @PathVariable Long sessionId,
            @PathVariable Long userId) {

        sessionUseCase.revoke(sessionId, userId);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/user/{userId}/revoke-all")
    public ResponseEntity<Void> revokeAll(
            @PathVariable Long userId) {

        sessionUseCase.revokeAll(userId);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<List<SessionResponse>> findByUsername(
            @PathVariable String username) {

        return ResponseEntity.ok(
                sessionUseCase.findByUsername(username)
        );
    }
}