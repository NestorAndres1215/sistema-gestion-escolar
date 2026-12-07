package com.colegio.gestionescolar.modules.infrastructure.persistence.repository;

import com.colegio.gestionescolar.modules.infrastructure.persistence.entity.UserStatusEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaUserStatusRepository extends JpaRepository<UserStatusEntity,Long> {
    Optional<UserStatusEntity> findByName(String name);

    boolean existsByName(String name);
}
