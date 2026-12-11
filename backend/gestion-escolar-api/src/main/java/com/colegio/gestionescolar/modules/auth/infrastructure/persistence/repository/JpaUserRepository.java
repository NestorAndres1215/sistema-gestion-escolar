
package com.colegio.gestionescolar.modules.auth.infrastructure.persistence.repository;

import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface JpaUserRepository extends JpaRepository<UserEntity, Long> {

    @Override
    @EntityGraph(attributePaths = {
            "status",
            "roles",
            "roles.permissions"
    })
    Optional<UserEntity> findById(Long id);

    @EntityGraph(attributePaths = {
            "status",
            "roles",
            "roles.permissions"
    })
    Optional<UserEntity> findByEmail(String email);

    Optional<UserEntity> findByUsernameOrEmail(String username, String email);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    List<UserEntity> findByStatusName(String name);

    @EntityGraph(attributePaths = {
            "status",
            "roles",
            "roles.permissions"
    })
    @Query("SELECT DISTINCT u FROM UserEntity u WHERE u.username = :username")
    Optional<UserEntity> findByUsername(@Param("username") String username);
}
