package com.colegio.gestionescolar.modules.auth.domain.port.repository;

import com.colegio.gestionescolar.modules.auth.domain.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface UserRepositoryPort {

    Page<User> getByStatus(String status, String search, Pageable pageable);

    List<User> search(String search, int limit);

    List<User> findRandom(int limit);

    Optional<User> findByEmail(String email);

    Optional<User> findById(Long id);

    Optional<User> findByUsername(String username);

    Optional<User> findByUsernameOrEmail(String username, String email);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    List<User> findByStatusName(String name);

    User save (User user);


}
