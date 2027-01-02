package com.colegio.gestionescolar.modules.auth.domain.port.usecase;

import com.colegio.gestionescolar.modules.auth.application.dto.request.PasswordRequest;
import com.colegio.gestionescolar.modules.auth.application.dto.response.UserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserUseCase {

    Page<UserResponse> getByStatus(String status, String search, Pageable pageable);

    List<UserResponse> search(String search);

    UserResponse save(String email, String username, String password, String role);

    UserResponse update(Long id, String email, String username, String role);

    UserResponse findByEmail(String email);

    UserResponse findById(Long id);

    UserResponse changePassword(Long userId, PasswordRequest request);

    void  activate(Long id);

    void deactivate(Long id);

    void addToSearchHistory(Long adminId, Long userId);

    List<UserResponse> getSearchHistory(Long adminId);

    void removeFromSearchHistory(Long adminId, Long userId);

    void clearSearchHistory(Long adminId);
}


