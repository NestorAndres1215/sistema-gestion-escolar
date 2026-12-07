package com.colegio.gestionescolar.modules.auth.infrastructure.controller;

import com.colegio.gestionescolar.modules.auth.application.dto.request.PermissionRequest;
import com.colegio.gestionescolar.modules.auth.application.dto.response.PermissionResponse;
import com.colegio.gestionescolar.modules.auth.domain.port.usecase.PermissionUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/permissions")
@RequiredArgsConstructor
@PreAuthorize("hasAuthority('ADMIN')")
public class PermissionController {

    private final PermissionUseCase permissionUseCase;

    @PostMapping
    public ResponseEntity<PermissionResponse> create(
            @RequestBody PermissionRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(permissionUseCase.create(request));
    }

    @GetMapping
    public ResponseEntity<List<PermissionResponse>> findAll() {
        return ResponseEntity.ok(permissionUseCase.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PermissionResponse> findById(
            @PathVariable Long id) {

        return ResponseEntity.ok(permissionUseCase.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PermissionResponse> update(
            @PathVariable Long id,
            @RequestBody PermissionRequest request) {

        return ResponseEntity.ok(
                permissionUseCase.update(id, request)
        );
    }

    @GetMapping("/module/{module}")
    public ResponseEntity<List<PermissionResponse>> findByModule(
            @PathVariable String module) {

        return ResponseEntity.ok(
                permissionUseCase.findByModule(module)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        permissionUseCase.delete(id);

        return ResponseEntity.noContent().build();
    }
}