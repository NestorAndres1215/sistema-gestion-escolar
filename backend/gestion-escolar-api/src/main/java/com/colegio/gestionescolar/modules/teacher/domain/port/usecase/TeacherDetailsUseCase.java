package com.colegio.gestionescolar.modules.teacher.domain.port.usecase;


import com.colegio.gestionescolar.modules.teacher.application.dto.teacher.TeacherListResponse;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_details.CreateTeacherDetailsRequest;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_details.TeacherDetailsResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

public interface TeacherDetailsUseCase {

    TeacherDetailsResponse create(
            CreateTeacherDetailsRequest teacherDetailsRequest,
            Long teacherId,
            MultipartFile cv
    );

    TeacherDetailsResponse update(
            CreateTeacherDetailsRequest teacherDetailsRequest,
            Long teacherId,
            MultipartFile cv
    );

    TeacherListResponse findByTeacherIdWithTeacher(Long teacherId);

    InputStream downloadCv(Long teacherId);
}