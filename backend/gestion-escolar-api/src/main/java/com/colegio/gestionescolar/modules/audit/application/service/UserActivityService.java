package com.colegio.gestionescolar.modules.audit.application.service;

import com.colegio.gestionescolar.modules.audit.application.dto.request.UserActivityRequest;
import com.colegio.gestionescolar.modules.audit.application.dto.response.UserActivityResponse;
import com.colegio.gestionescolar.modules.audit.application.mapper.UserActivityMapper;
import com.colegio.gestionescolar.modules.audit.domain.model.UserActivity;
import com.colegio.gestionescolar.modules.audit.domain.port.repository.UserActivityRepositoryPort;
import com.colegio.gestionescolar.modules.audit.domain.port.usecase.UserActivityUseCase;
import com.colegio.gestionescolar.modules.auth.domain.enums.StateEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserActivityService implements UserActivityUseCase {

    private final UserActivityRepositoryPort userActivityRepositoryPort;
    private final UserActivityMapper userActivityMapper;

    @Override
    public Page<UserActivityResponse> findWithFilters(
            String email,
            StateEnum status,
            String action,
            LocalDateTime dateFrom,
            LocalDateTime dateTo,
            int page,
            int size,
            String sort
    ) {
        Sort sortOrder = Sort.by(
                sort.equalsIgnoreCase("asc")
                        ? Sort.Direction.ASC
                        : Sort.Direction.DESC,
                "createdAt"
        );

        Pageable pageable = PageRequest.of(page, size, sortOrder);

        return userActivityRepositoryPort
                .findWithFilters(email, status, action, dateFrom, dateTo, pageable)
                .map(userActivityMapper::toResponse);
    }

    @Override
    public UserActivityResponse save(UserActivityRequest userActivityRequest) {
        UserActivity userActivity = userActivityMapper.toDomain(userActivityRequest);

        return userActivityMapper.toResponse(
                userActivityRepositoryPort.save(userActivity)
        );
    }

    @Override
    public UserActivityResponse findById(Long id) {
        return userActivityMapper.toResponse(findUserActivity(id));
    }

    @Override
    public void activate(Long id) {
        updateStatus(id, StateEnum.ACTIVE);
    }

    @Override
    public void deactivate(Long id) {
        updateStatus(id, StateEnum.INACTIVE);
    }

    private void updateStatus(Long id, StateEnum status) {
        UserActivity userActivity = findUserActivity(id);
        userActivity.setStatus(status);
        userActivityRepositoryPort.save(userActivity);
    }

    private UserActivity findUserActivity(Long id) {
        return userActivityRepositoryPort.findById(id)
                .orElseThrow(() -> new RuntimeException("Actividad de usuario no encontrada"));
    }
}