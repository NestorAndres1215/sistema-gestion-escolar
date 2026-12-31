package com.colegio.gestionescolar.modules.auth.infrastructure.persistence.adapter;

import com.colegio.gestionescolar.shared.enums.StateEnum;
import com.colegio.gestionescolar.modules.auth.domain.model.Session;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.SessionRepositoryPort;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.entity.SessionEntity;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.mapper.SessionPersistenceMapper;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.repository.JpaSessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class SessionRepositoryAdapter implements SessionRepositoryPort {

    private final JpaSessionRepository jpaSessionRepository;
    private final SessionPersistenceMapper sessionPersistenceMapper;

    @Override
    public Optional<Session> findById(Long id) {
        return jpaSessionRepository.findById(id)
                .map(sessionPersistenceMapper::toDomain);
    }

    @Override
    public List<Session> findByUserId(Long userId) {
        return jpaSessionRepository.findByUserId(userId)
                .stream()
                .map(sessionPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<Session> findByUserIdAndStatus(Long userId, StateEnum status) {
        return jpaSessionRepository.findByUserIdAndStatus(userId, status)
                .stream()
                .map(sessionPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Session> findByIdAndUserId(Long id, Long userId) {
        return jpaSessionRepository.findByIdAndUserId(id, userId)
                .map(sessionPersistenceMapper::toDomain);
    }

    @Override
    public Session save(Session session) {
        SessionEntity entity = sessionPersistenceMapper.toEntity(session);
        SessionEntity saved = jpaSessionRepository.save(entity);
        return sessionPersistenceMapper.toDomain(saved);
    }

    @Override
    public List<Session> findByUsername(String username) {
        return jpaSessionRepository.findByUserUsername(username)
                .stream()
                .map(sessionPersistenceMapper::toDomain)
                .toList();
    }
}