package com.colegio.gestionescolar.modules.infrastructure.adapter.out.persistence;

import com.colegio.gestionescolar.modules.domain.model.UserStatus;
import com.colegio.gestionescolar.modules.domain.port.repository.UserStatusRepositoryPort;
import com.colegio.gestionescolar.modules.infrastructure.persistence.mapper.UserStatusPersistenceMapper;
import com.colegio.gestionescolar.modules.infrastructure.persistence.repository.JpaUserStatusRepository;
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