package com.colegio.gestionescolar.modules.auth.domain.port.repository;

import com.colegio.gestionescolar.modules.auth.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepositoryPort {


    Optional<User> findByEmail(String email);

    Optional<User> findById(Long id);

    Optional<User> findByUsername(String username);

    Optional<User> findByUsernameOrEmail(String username, String email);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    List<User> findByStatusName(String name);

    User save (User user);


}
