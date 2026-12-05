package com.colegio.gestionescolar.modules.domain.port.usecase;

import com.colegio.gestionescolar.modules.application.dto.response.SessionResponse;

import java.util.List;

public interface SessionUseCase {

    List<SessionResponse> findByUserId(Long userId);

    SessionResponse findById(Long sessionId, Long userId);

    void revoke(Long sessionId, Long userId);

    void revokeAll(Long userId);
}