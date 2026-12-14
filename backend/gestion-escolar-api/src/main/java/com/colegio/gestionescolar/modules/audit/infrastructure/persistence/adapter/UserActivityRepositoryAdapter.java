package com.colegio.gestionescolar.modules.audit.infrastructure.persistence.adapter;

import com.colegio.gestionescolar.modules.audit.domain.model.UserActivity;
import com.colegio.gestionescolar.modules.audit.domain.port.repository.UserActivityRepositoryPort;
import com.colegio.gestionescolar.modules.audit.infrastructure.persistence.entity.UserActivityEntity;
import com.colegio.gestionescolar.modules.audit.infrastructure.persistence.mapper.UserActivityPersistenceMapper;
import com.colegio.gestionescolar.modules.audit.infrastructure.persistence.repository.JpaUserActivityRepository;
import com.colegio.gestionescolar.modules.auth.domain.enums.StateEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserActivityRepositoryAdapter implements UserActivityRepositoryPort {

    private final JpaUserActivityRepository jpaUserActivityRepository;
    private final UserActivityPersistenceMapper userActivityPersistenceMapper;

    @Override
    public Optional<UserActivity> findById(Long id) {
        return jpaUserActivityRepository.findById(id)
                .map(userActivityPersistenceMapper::toDomain);
    }

    @Override
    public UserActivity save(UserActivity userActivity) {
        UserActivityEntity entity = userActivityPersistenceMapper.toEntity(userActivity);
        UserActivityEntity saved = jpaUserActivityRepository.save(entity);
        return userActivityPersistenceMapper.toDomain(saved);
    }

    @Override
    public Page<UserActivity> findWithFilters(
            String email,
            StateEnum status,
            String action,
            LocalDateTime dateFrom,
            LocalDateTime dateTo,
            Pageable pageable
    ) {
        return jpaUserActivityRepository.findWithFilters(
                email,
                status,
                action,
                dateFrom,
                dateTo,
                pageable
        ).map(userActivityPersistenceMapper::toDomain);
    }
}