package com.colegio.gestionescolar.modules.auth.application.mapper;

import com.colegio.gestionescolar.modules.auth.application.dto.response.AuthResponse;
import com.colegio.gestionescolar.modules.auth.application.dto.response.TokenResponse;
import com.colegio.gestionescolar.modules.auth.domain.model.Permission;
import com.colegio.gestionescolar.modules.auth.domain.model.User;
import com.colegio.gestionescolar.shared.enums.StatusEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class AuthMapper {

    private final UserMapper userMapper;

    public TokenResponse toTokenResponse(
            String accessToken,
            String refreshToken,
            long accessTokenExpiration) {

        return new TokenResponse(
                accessToken,
                refreshToken,
                "Bearer",
                accessTokenExpiration / 1000
        );
    }

    public AuthResponse toAuthResponse(User user, TokenResponse tokens) {
        return new AuthResponse(
                userMapper.toResponse(user),
                tokens
        );
    }

    public List<String> toRoles(User user) {
        return user.getRoles()
                .stream()
                .filter(role -> role.getStatus() == StatusEnum.ACTIVE)
                .flatMap(role -> role.getPermissions().stream())
                .map(Permission::getName)
                .distinct()
                .toList();
    }

}