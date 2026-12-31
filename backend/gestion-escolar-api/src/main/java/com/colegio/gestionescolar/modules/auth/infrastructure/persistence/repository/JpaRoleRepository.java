package com.colegio.gestionescolar.modules.auth.infrastructure.persistence.repository;

import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.entity.RoleEntity;
import com.colegio.gestionescolar.shared.enums.StatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JpaRoleRepository extends JpaRepository<RoleEntity, Long> {

    Optional<RoleEntity> findByName(String name);

    boolean existsByName(String name);

    List<RoleEntity> findByStatus(StatusEnum status);

}