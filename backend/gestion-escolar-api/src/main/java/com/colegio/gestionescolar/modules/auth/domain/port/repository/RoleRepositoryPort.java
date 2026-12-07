package com.colegio.gestionescolar.modules.auth.domain.port.repository;

import com.colegio.gestionescolar.modules.auth.domain.model.Role;

import java.util.List;
import java.util.Optional;

public interface RoleRepositoryPort {

    Optional<Role> findById(Long id);

    Optional<Role> findByName(String name);

    List<Role> findAll();

    boolean existsByName(String name);

    List<Role> findByActiveTrue();

    Role save(Role role);

}