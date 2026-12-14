package com.colegio.gestionescolar.modules.audit.application.mapper;

import com.colegio.gestionescolar.modules.audit.application.dto.request.UserActivityRequest;
import com.colegio.gestionescolar.modules.audit.application.dto.response.UserActivityResponse;
import com.colegio.gestionescolar.modules.audit.domain.model.UserActivity;
import org.springframework.stereotype.Component;

@Component
public class UserActivityMapper {

    public UserActivityResponse toResponse(UserActivity userActivity) {
        return new UserActivityResponse(
                userActivity.getId(),
                userActivity.getAction(),
                userActivity.getDetail(),
                userActivity.getModule(),
                userActivity.getCreatedAt().toLocalDate(),
                userActivity.getCreatedAt().toLocalTime(),
                userActivity.getStatus().name(),
                userActivity.getUser().getUsername(),
                userActivity.getUser().getEmail()
        );
    }


    public UserActivity toDomain(UserActivityRequest request) {
        return UserActivity.builder()
                .action(request.action())
                .detail(request.detail())
                .module(request.module())
                .build();
    }
}