package com.colegio.gestionescolar.modules.infrastructure.adapter.out.persistence.repository;

import com.colegio.gestionescolar.modules.domain.model.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaUserStatusRepository extends JpaRepository<UserStatus,Long> {
    Optional<UserStatus> findByName(String name);

    boolean existsByName(String name);
}
