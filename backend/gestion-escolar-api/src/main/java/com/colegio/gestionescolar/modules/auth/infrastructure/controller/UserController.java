package com.colegio.gestionescolar.modules.auth.infrastructure.controller;

import com.colegio.gestionescolar.modules.auth.application.dto.request.PasswordRequest;
import com.colegio.gestionescolar.modules.auth.application.dto.response.UserResponse;
import com.colegio.gestionescolar.modules.auth.domain.port.usecase.UserUseCase;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserUseCase userUseCase;


    @GetMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Page<UserResponse>> getByStatus(
            @RequestParam String status,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size,
            @RequestParam(required = false) String search
    ) {

        return ResponseEntity.ok(
                userUseCase.getByStatus(
                        status,
                        search,
                        PageRequest.of(page, size)
                )
        );

    }

    @GetMapping("/search")
    public ResponseEntity<List<UserResponse>> search(@RequestParam(required = false) String search) {
        return ResponseEntity.ok(userUseCase.search(search));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<UserResponse> save(
            @RequestParam String email,
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String role) {

        UserResponse response = userUseCase.save(
                email,
                username,
                password,
                role
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<UserResponse> update(
            @PathVariable Long id,
            @RequestParam String email,
            @RequestParam String username,
            @RequestParam String role) {

        UserResponse response = userUseCase.update(
                id,
                email,
                username,
                role
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UserResponse> findByEmail(
            @PathVariable String email) {

        return ResponseEntity.ok(userUseCase.findByEmail(email));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> findById(
            @PathVariable Long id) {

        return ResponseEntity.ok(userUseCase.findById(id));
    }

    @PatchMapping("/{id}/password")
    public ResponseEntity<UserResponse> changePassword(
            @PathVariable Long id,
            @RequestBody PasswordRequest request) {

        return ResponseEntity.ok(
                userUseCase.changePassword(id, request)
        );
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<Void> activate(
            @PathVariable Long id) {

        userUseCase.activate(id);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivate(
            @PathVariable Long id) {

        userUseCase.deactivate(id);

        return ResponseEntity.noContent().build();
    }
}