package com.colegio.gestionescolar.modules.auth.domain.port.usecase;

import com.colegio.gestionescolar.modules.auth.application.dto.response.SessionResponse;

import java.util.List;

public interface SessionUseCase {

    List<SessionResponse> findByUserId(Long userId);

    SessionResponse findById(Long sessionId, Long userId);

    void revoke(Long sessionId, Long userId);

    void revokeAll(Long userId);
    List<SessionResponse> findByUsername(String username);
}