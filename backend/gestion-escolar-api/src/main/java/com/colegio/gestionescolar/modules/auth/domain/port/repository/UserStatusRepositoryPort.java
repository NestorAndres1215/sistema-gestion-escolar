package com.colegio.gestionescolar.modules.auth.domain.port.repository;

import com.colegio.gestionescolar.modules.auth.domain.model.UserStatus;

import java.util.Optional;

public interface UserStatusRepositoryPort {

    Optional<UserStatus> findByName(String name);

    boolean existsByName(String name);
}
