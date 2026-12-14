package com.colegio.gestionescolar.modules.audit.domain.port.repository;

import com.colegio.gestionescolar.modules.audit.domain.model.UserActivity;
import com.colegio.gestionescolar.modules.auth.domain.enums.StateEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.Optional;

public interface UserActivityRepositoryPort {

    Optional<UserActivity> findById(Long id);

    UserActivity save (UserActivity userActivity);

    Page<UserActivity> findWithFilters(
            String email,
            StateEnum status,
            String action,
            LocalDateTime dateFrom,
            LocalDateTime dateTo,
            Pageable pageable
    );
}
