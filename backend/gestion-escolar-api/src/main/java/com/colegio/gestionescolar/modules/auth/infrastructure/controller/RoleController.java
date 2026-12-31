package com.colegio.gestionescolar.modules.auth.infrastructure.controller;

import com.colegio.gestionescolar.modules.auth.application.dto.request.RoleRequest;
import com.colegio.gestionescolar.modules.auth.application.dto.response.RoleResponse;
import com.colegio.gestionescolar.modules.auth.domain.port.usecase.RoleUseCase;
import com.colegio.gestionescolar.shared.enums.StatusEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/roles")
@PreAuthorize("hasAuthority('ADMIN')")
@RequiredArgsConstructor
public class RoleController {

    private final RoleUseCase roleUseCase;

    @PostMapping
    public ResponseEntity<RoleResponse> create(
            @RequestBody RoleRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(roleUseCase.create(request));
    }

    @GetMapping
    public ResponseEntity<List<RoleResponse>> findAll() {
        return ResponseEntity.ok(roleUseCase.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoleResponse> findById(
            @PathVariable Long id) {

        return ResponseEntity.ok(roleUseCase.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoleResponse> update(
            @PathVariable Long id,
            @RequestBody RoleRequest request) {

        return ResponseEntity.ok(roleUseCase.update(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> changeStatus(
            @PathVariable Long id,
            @RequestParam StatusEnum status) {

        roleUseCase.changeStatus(id, status);

        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/permissions")
    public ResponseEntity<RoleResponse> assignPermissions(
            @PathVariable Long id,
            @RequestBody Set<Long> permissionIds) {

        return ResponseEntity.ok(
                roleUseCase.assignPermissions(id, permissionIds)
        );
    }
}