package com.colegio.gestionescolar.modules.infrastructure.adapter.out.persistence.repository;

import com.colegio.gestionescolar.modules.domain.enums.StateEnum;
import com.colegio.gestionescolar.modules.infrastructure.adapter.out.persistence.entity.SessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JpaSessionRepository extends JpaRepository<SessionEntity, String> {

    List<SessionEntity> findByUserId(Long userId);

    List<SessionEntity> findByUserIdAndStatus(
            Long userId,
            StateEnum status
    );

    Optional<SessionEntity> findByIdAndUserId(
            String id,
            Long userId
    );

    long countByUserIdAndStatus(
            Long userId,
            StateEnum status
    );

}