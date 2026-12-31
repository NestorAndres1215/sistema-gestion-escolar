package com.colegio.gestionescolar.modules.auth.domain.port.repository;

import com.colegio.gestionescolar.shared.enums.StateEnum;
import com.colegio.gestionescolar.modules.auth.domain.model.Session;
import java.util.List;
import java.util.Optional;

public interface SessionRepositoryPort {
    Optional<Session>  findById(Long id);

    List<Session> findByUserId(Long userId);

    List<Session> findByUserIdAndStatus(
            Long userId,
            StateEnum status
    );

    Optional<Session> findByIdAndUserId(
            Long id,
            Long userId
    );

    Session save (Session session);

    List<Session> findByUsername(String username);
}
