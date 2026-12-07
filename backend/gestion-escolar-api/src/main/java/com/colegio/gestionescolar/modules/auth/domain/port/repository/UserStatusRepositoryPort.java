package com.colegio.gestionescolar.modules.domain.port.repository;

import com.colegio.gestionescolar.modules.domain.model.UserStatus;

import java.util.Optional;

public interface UserStatusRepositoryPort {

    Optional<UserStatus> findByName(String name);

    boolean existsByName(String name);
}
