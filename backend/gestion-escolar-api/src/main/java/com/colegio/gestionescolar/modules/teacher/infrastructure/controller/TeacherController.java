package com.colegio.gestionescolar.modules.teacher.infrastructure.controller;

import com.colegio.gestionescolar.modules.teacher.application.dto.teacher.TeacherRequest;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher.TeacherResponse;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher.UpdateTeacherRequest;
import com.colegio.gestionescolar.modules.teacher.domain.port.usecase.TeacherUseCase;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherUseCase teacherUseCase;

    @GetMapping
    public ResponseEntity<Page<TeacherResponse>> findByAllStatus(
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size,
            @RequestParam(required = false) String search
    ) {
        return ResponseEntity.ok(
                teacherUseCase.findByAllStatus(
                        status,
                        search,
                        PageRequest.of(page, size)
                )
        );
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<TeacherResponse> create(
            @Valid @RequestPart("teacher") TeacherRequest teacherRequest,
            @RequestPart(value = "foto", required = false) MultipartFile foto,
            @RequestPart(value = "cv", required = false) MultipartFile cv
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(teacherUseCase.create(teacherRequest, foto, cv));
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<TeacherResponse> update(
            @PathVariable Long id,
            @Valid @RequestPart("teacher") UpdateTeacherRequest teacherRequest,
            @RequestPart(value = "foto", required = false) MultipartFile foto,
            @RequestPart(value = "cv", required = false) MultipartFile cv
    ) {
        return ResponseEntity.ok(
                teacherUseCase.update(teacherRequest, id, foto, cv)
        );
    }

    @GetMapping("/search")
    public ResponseEntity<List<TeacherResponse>> search(
            @RequestParam(required = false) String search
    ) {
        return ResponseEntity.ok(teacherUseCase.search(search));
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<Void> activate(@PathVariable Long id) {
        teacherUseCase.activate(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivate(@PathVariable Long id) {
        teacherUseCase.deactivate(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/photo/download")
    public ResponseEntity<InputStreamResource> downloadPhoto(@PathVariable Long id) {
        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"photo.webp\""
                )
                .contentType(MediaType.parseMediaType("image/webp"))
                .body(new InputStreamResource(teacherUseCase.downloadPhoto(id)));
    }
}
