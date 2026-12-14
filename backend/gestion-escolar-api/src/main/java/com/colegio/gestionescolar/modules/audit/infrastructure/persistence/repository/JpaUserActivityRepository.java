package com.colegio.gestionescolar.modules.audit.infrastructure.persistence.repository;

import com.colegio.gestionescolar.modules.audit.infrastructure.persistence.entity.UserActivityEntity;
import com.colegio.gestionescolar.modules.auth.domain.enums.StateEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface JpaUserActivityRepository extends JpaRepository<UserActivityEntity, Long> {

    @Query("""
            SELECT u
            FROM UserActivityEntity u
            WHERE u.user.email = :email
              AND (:status IS NULL OR u.status = :status)
              AND (:action IS NULL OR LOWER(u.action) LIKE LOWER(CONCAT('%', :action, '%')))
              AND (:dateFrom IS NULL OR u.createdAt >= :dateFrom)
              AND (:dateTo IS NULL OR u.createdAt <= :dateTo)
            """)
    Page<UserActivityEntity> findWithFilters(
            @Param("email") String email,
            @Param("status") StateEnum status,
            @Param("action") String action,
            @Param("dateFrom") LocalDateTime dateFrom,
            @Param("dateTo") LocalDateTime dateTo,
            Pageable pageable
    );
}