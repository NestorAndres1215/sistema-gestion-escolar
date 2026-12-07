package com.colegio.gestionescolar.modules.auth.domain.port.usecase;

import com.colegio.gestionescolar.modules.auth.application.dto.request.PasswordRequest;
import com.colegio.gestionescolar.modules.auth.application.dto.response.UserResponse;

public interface UserUseCase {

    UserResponse save(String email, String username, String password, String role);

    UserResponse update(Long id, String email, String username, String role);

    UserResponse findByEmail(String email);

    UserResponse findById(Long id);

    UserResponse changePassword(Long userId, PasswordRequest request);

    void  activate(Long id);

    void deactivate(Long id);

}
