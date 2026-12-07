package com.colegio.gestionescolar.modules.auth.application.validator;

import com.colegio.gestionescolar.modules.auth.domain.model.User;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.UserRepositoryPort;
import com.colegio.gestionescolar.shared.exception.general.ResourceAlreadyExistsException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserValidator {

    private final UserRepositoryPort userRepositoryPort;

    public void validateUserDoesNotExist(String email, String username) {

        if (userRepositoryPort.existsByEmail(email)) {
            throw new ResourceAlreadyExistsException("El correo ya esta registrado");
        }

        if (userRepositoryPort.existsByUsername(username)) {
            throw new ResourceAlreadyExistsException("El usuario ya esta registrado");
        }
    }

    public void validateUserUpdate(User existingUser, String email, String username) {

        if (!existingUser.getEmail().equals(email)
                && userRepositoryPort.existsByEmail(email)) {
            throw new ResourceAlreadyExistsException("El correo ya esta registrado");
        }

        if (!existingUser.getUsername().equals(username)
                && userRepositoryPort.existsByUsername(username)) {
            throw new ResourceAlreadyExistsException("El usuario ya esta registrado");
        }
    }
}