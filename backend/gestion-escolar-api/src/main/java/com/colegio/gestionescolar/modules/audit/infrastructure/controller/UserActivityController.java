package com.colegio.gestionescolar.modules.audit.infrastructure.controller;

import com.colegio.gestionescolar.modules.audit.application.dto.request.UserActivityRequest;
import com.colegio.gestionescolar.modules.audit.application.dto.response.UserActivityResponse;
import com.colegio.gestionescolar.modules.audit.domain.port.usecase.UserActivityUseCase;
import com.colegio.gestionescolar.shared.enums.StateEnum;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/audit/activities")
@RequiredArgsConstructor
public class UserActivityController {

    private final UserActivityUseCase userActivityUseCase;

    @GetMapping
    public ResponseEntity<Page<UserActivityResponse>> findWithFilters(
            @RequestParam String email,
            @RequestParam(required = false) StateEnum status,
            @RequestParam(required = false) String action,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime dateFrom,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime dateTo,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size,
            @RequestParam(defaultValue = "desc") String sort
    ) {
        return ResponseEntity.ok(
                userActivityUseCase.findWithFilters(
                        email,
                        status,
                        action,
                        dateFrom,
                        dateTo,
                        page,
                        size,
                        sort
                )
        );
    }

    @PostMapping
    public ResponseEntity<UserActivityResponse> save(
            @Valid @RequestBody UserActivityRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userActivityUseCase.save(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserActivityResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(userActivityUseCase.findById(id));
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<Void> activate(@PathVariable Long id) {
        userActivityUseCase.activate(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivate(@PathVariable Long id) {
        userActivityUseCase.deactivate(id);
        return ResponseEntity.noContent().build();
    }
}