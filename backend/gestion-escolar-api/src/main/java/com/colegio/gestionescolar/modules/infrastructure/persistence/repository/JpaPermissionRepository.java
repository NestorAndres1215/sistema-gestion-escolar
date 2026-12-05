package com.colegio.gestionescolar.modules.infrastructure.adapter.out.persistence.repository;

import com.colegio.gestionescolar.modules.infrastructure.adapter.out.persistence.entity.PermissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JpaPermissionRepository extends JpaRepository<PermissionEntity, Long> {

    Optional<PermissionEntity> findByName(String name);

    boolean existsByName(String name);

    List<PermissionEntity> findByModule(String module);

}
