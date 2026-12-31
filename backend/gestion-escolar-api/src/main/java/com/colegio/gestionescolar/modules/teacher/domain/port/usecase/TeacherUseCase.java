package com.colegio.gestionescolar.modules.teacher.domain.port.usecase;

import com.colegio.gestionescolar.modules.teacher.application.dto.teacher.TeacherRequest;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher.TeacherResponse;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher.UpdateTeacherRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.List;

public interface TeacherUseCase {

    Page<TeacherResponse> findByAllStatus(
            String status,
            String search,
            Pageable pageable
    );

    TeacherResponse create(
            TeacherRequest teacherRequest,
            MultipartFile foto ,
            MultipartFile cv
    );

    TeacherResponse update(
            UpdateTeacherRequest teacherRequest,
            Long id,
            MultipartFile foto,
            MultipartFile cv
    );

    List<TeacherResponse> search(String search);

    void activate(Long id);

    void deactivate(Long id);


    InputStream downloadPhoto(Long teacherId);
}