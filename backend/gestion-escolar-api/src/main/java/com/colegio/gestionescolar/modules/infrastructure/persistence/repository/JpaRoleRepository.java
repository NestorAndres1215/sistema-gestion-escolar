package com.colegio.gestionescolar.modules.infrastructure.adapter.out.persistence.repository;

import com.colegio.gestionescolar.modules.infrastructure.adapter.out.persistence.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JpaRoleRepository extends JpaRepository<RoleEntity, Long> {

    Optional<RoleEntity> findByName(String name);

    boolean existsByName(String name);

    List<RoleEntity> findByActiveTrue();

}