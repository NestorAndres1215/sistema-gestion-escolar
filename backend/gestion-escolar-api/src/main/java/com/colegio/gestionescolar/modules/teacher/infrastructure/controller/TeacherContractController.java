package com.colegio.gestionescolar.modules.teacher.infrastructure.controller;


import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_contract.CreateTeacherContractRequest;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_contract.TeacherContractResponse;
import com.colegio.gestionescolar.modules.teacher.domain.port.usecase.TeacherContractUseCase;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@RequiredArgsConstructor
@RestController
@RequestMapping("/teacher-contract")
public class TeacherContractController {

    private final TeacherContractUseCase teacherContractUseCase;

    @GetMapping("/teacher/{code}")
    public ResponseEntity<Page<TeacherContractResponse>> findWithFilters(
            @PathVariable String code,
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size,
            @RequestParam(defaultValue = "desc") String sort
    ) {
        return ResponseEntity.ok(
                teacherContractUseCase.findWithFilters(
                        code,
                        startDate,
                        endDate,
                        page,
                        size,
                        sort
                )
        );
    }

    @PostMapping("/{id}")
    public ResponseEntity<TeacherContractResponse> create(
            @PathVariable Long id,
            @Valid @RequestBody CreateTeacherContractRequest createTeacherContractRequest
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(teacherContractUseCase.create(createTeacherContractRequest, id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeacherContractResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(teacherContractUseCase.findById(id));
    }

}