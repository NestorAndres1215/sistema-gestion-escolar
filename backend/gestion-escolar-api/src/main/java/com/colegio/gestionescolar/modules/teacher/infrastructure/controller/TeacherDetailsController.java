package com.colegio.gestionescolar.modules.teacher.infrastructure.controller;

import com.colegio.gestionescolar.modules.teacher.application.dto.teacher.TeacherListResponse;
import com.colegio.gestionescolar.modules.teacher.domain.port.usecase.TeacherDetailsUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/teacher-details")
public class TeacherDetailsController {

    private final TeacherDetailsUseCase teacherDetailsUseCase;

    @GetMapping("/{id}/cv/download")
    public ResponseEntity<InputStreamResource> downloadCv(@PathVariable Long id) {
        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"cv.pdf\""
                )
                .contentType(MediaType.APPLICATION_PDF)
                .body(new InputStreamResource(teacherDetailsUseCase.downloadCv(id)));
    }


    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<TeacherListResponse> findByTeacherId(@PathVariable Long teacherId) {
        return ResponseEntity.ok(teacherDetailsUseCase.findByTeacherIdWithTeacher(teacherId));
    }

}
