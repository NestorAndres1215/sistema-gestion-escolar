
package com.colegio.gestionescolar.modules.auth.infrastructure.persistence.repository;

import com.colegio.gestionescolar.shared.enums.StateEnum;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.entity.SessionEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JpaSessionRepository extends JpaRepository<SessionEntity, Long> {


    @EntityGraph(attributePaths = {
            "user",
            "user.status",
            "user.roles",
            "user.roles.permissions"
    })
    Optional<SessionEntity> findById(Long id);

    @EntityGraph(attributePaths = {
            "user",
            "user.status",
            "user.roles"
    })
    List<SessionEntity> findByUserId(Long userId);

    @EntityGraph(attributePaths = {
            "user",
            "user.status",
            "user.roles"
    })
    List<SessionEntity> findByUserIdAndStatus(
            Long userId,
            StateEnum status
    );

    @EntityGraph(attributePaths = {
            "user",
            "user.status",
            "user.roles"
    })
    Optional<SessionEntity> findByIdAndUserId(
            Long id,
            Long userId
    );

    long countByUserIdAndStatus(
            Long userId,
            StateEnum status
    );

    @EntityGraph(attributePaths = {
            "user",
            "user.status",
            "user.roles",
            "user.roles.permissions"
    })
    List<SessionEntity> findByUserUsername(String username);
}
