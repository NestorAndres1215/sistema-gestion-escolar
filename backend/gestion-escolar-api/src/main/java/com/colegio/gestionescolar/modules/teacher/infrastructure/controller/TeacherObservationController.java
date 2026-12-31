package com.colegio.gestionescolar.modules.teacher.infrastructure.controller;

import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_observation.CreateTeacherObservationRequest;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_observation.TeacherObservationResponse;

import com.colegio.gestionescolar.modules.teacher.domain.port.usecase.TeacherObservationUseCase;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@RequiredArgsConstructor
@RestController
@RequestMapping("/teacher-observation")
public class TeacherObservationController {

    private final TeacherObservationUseCase teacherObservationUseCase;

    @GetMapping
    public ResponseEntity<Page<TeacherObservationResponse>> findByFilters(
            @RequestParam(required = false) String teacherCode,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size
    ) {
        return ResponseEntity.ok(
                teacherObservationUseCase.findByFilters(
                        teacherCode,
                        startDate,
                        endDate,
                        PageRequest.of(page, size)
                )
        );
    }


    @GetMapping("/teacher/{id}")
    public ResponseEntity<TeacherObservationResponse> findByTeacherId(@PathVariable Long id) {
        return ResponseEntity.ok(teacherObservationUseCase.findByTeacher_Id(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeacherObservationResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(teacherObservationUseCase.findById(id));
    }

    @PostMapping
    public ResponseEntity<TeacherObservationResponse> save(
            @Valid @RequestBody CreateTeacherObservationRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(teacherObservationUseCase.save(request));
    }

}