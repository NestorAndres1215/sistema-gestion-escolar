package com.colegio.gestionescolar.modules.auth.infrastructure.persistence.adapter;

import com.colegio.gestionescolar.modules.auth.domain.model.UserStatus;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.UserStatusRepositoryPort;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.mapper.UserStatusPersistenceMapper;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.repository.JpaUserStatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserStatusRepositoryAdapter implements UserStatusRepositoryPort {

    private final JpaUserStatusRepository jpaUserStatusRepository;
    private final UserStatusPersistenceMapper userStatusPersistenceMapper;

    @Override
    public Optional<UserStatus> findByName(String name) {
        return jpaUserStatusRepository.findByName(name)
                .map(userStatusPersistenceMapper::toDomain);
    }

    @Override
    public boolean existsByName(String name) {
        return jpaUserStatusRepository.existsByName(name);
    }
}