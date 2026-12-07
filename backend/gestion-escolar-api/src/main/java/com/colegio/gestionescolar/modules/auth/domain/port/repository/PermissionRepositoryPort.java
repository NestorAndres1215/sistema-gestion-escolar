package com.colegio.gestionescolar.modules.auth.domain.port.repository;


import com.colegio.gestionescolar.modules.auth.domain.model.Permission;

import java.util.List;
import java.util.Optional;
import java.util.Set;


public interface PermissionRepositoryPort {

    Optional<Permission> findById(Long id);

    Optional<Permission> findByName(String name);

    Permission save (Permission permission);

    List<Permission> findAll();

    void deleteById(Long id);

    boolean existsByName(String name);

    List<Permission> findByModule(String module);

    List<Permission> findAllById(Set<Long> ids);
}