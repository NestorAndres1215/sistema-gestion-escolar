package com.colegio.gestionescolar.modules.auth.application.validator;


import com.colegio.gestionescolar.modules.auth.application.dto.request.PasswordRequest;
import com.colegio.gestionescolar.modules.auth.application.dto.request.UpdatePasswordRequest;
import com.colegio.gestionescolar.modules.auth.domain.model.User;
import com.colegio.gestionescolar.shared.exception.general.BusinessException;
import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PasswordValidator {

    private final PasswordEncoder passwordEncoder;

    public void validateChangePassword(User user, PasswordRequest request) {
        if (!passwordEncoder.matches(request.currentPassword(), user.getPassword())) {
            throw new BusinessException("La contraseña actual es incorrecta.");
        }

        if (passwordEncoder.matches(request.newPassword(), user.getPassword())) {
            throw new BusinessException("La nueva contraseña no puede ser igual a la contraseña actual.");
        }

        if (!request.newPassword().equals(request.confirmNewPassword())) {
            throw new BusinessException("La confirmación de la contraseña no coincide.");
        }
    }

    public void validateUpdateChangePassword(User user, UpdatePasswordRequest request) {
        if (passwordEncoder.matches(request.newPassword(), user.getPassword())) {
            throw new BusinessException("La nueva contraseña no puede ser igual a la contraseña actual.");
        }

        if (!request.newPassword().equals(request.confirmNewPassword())) {
            throw new BusinessException("La confirmación de la contraseña no coincide.");
        }
    }
}