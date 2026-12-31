package com.colegio.gestionescolar.modules.teacher.application.service;

import com.colegio.gestionescolar.modules.file.application.dto.request.FileDownloadRequest;
import com.colegio.gestionescolar.modules.file.domain.port.usecase.FileUseCase;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher.TeacherListResponse;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_details.CreateTeacherDetailsRequest;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_details.TeacherDetailsResponse;
import com.colegio.gestionescolar.modules.teacher.application.mapper.TeacherDetailsMapper;
import com.colegio.gestionescolar.modules.teacher.domain.model.Teacher;
import com.colegio.gestionescolar.modules.teacher.domain.model.TeacherDetails;
import com.colegio.gestionescolar.modules.teacher.domain.port.repository.TeacherDetailsRepositoryPort;
import com.colegio.gestionescolar.modules.teacher.domain.port.repository.TeacherRepositoryPort;
import com.colegio.gestionescolar.modules.teacher.domain.port.usecase.TeacherDetailsUseCase;
import com.colegio.gestionescolar.shared.exception.general.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

@Service
@RequiredArgsConstructor
public class TeacherDetailsService implements TeacherDetailsUseCase {

    private final TeacherDetailsRepositoryPort teacherDetailsRepositoryPort;
    private final TeacherRepositoryPort teacherRepositoryPort;
    private final TeacherDetailsMapper teacherDetailsMapper;
    private final FileUseCase fileUseCase;

    @Override
    public TeacherDetailsResponse create(
            CreateTeacherDetailsRequest teacherDetailsRequest,
            Long teacherId,
            MultipartFile cv
    ) {
        Teacher teacher = findTeacherById(teacherId);

        TeacherDetails teacherDetails = teacherDetailsMapper.toDomain(
                teacherDetailsRequest,
                teacher
        );

        if (cv != null && !cv.isEmpty()) {
            teacherDetails.setCurriculum(uploadCurriculum(cv, teacherId));
        }

        return teacherDetailsMapper.toResponse(
                teacherDetailsRepositoryPort.save(teacherDetails)
        );
    }

    @Override
    public TeacherDetailsResponse update(
            CreateTeacherDetailsRequest teacherDetailsRequest,
            Long teacherId,
            MultipartFile cv
    ) {
        Teacher teacher = findTeacherById(teacherId);

        TeacherDetails teacherDetails = findTeacherDetailsByTeacherId(teacherId);

        teacherDetailsMapper.updateDomain(teacherDetailsRequest, teacherDetails);

        if (cv != null && !cv.isEmpty()) {
            String cvPath = "teachers/" + teacher.getId() + "/cv.pdf";

            fileUseCase.updateImage(
                    cvPath,
                    cv.getOriginalFilename(),
                    cv
            );

            teacherDetails.setCurriculum(cvPath);
        }

        return teacherDetailsMapper.toResponse(
                teacherDetailsRepositoryPort.save(teacherDetails)
        );
    }


    @Override
    public TeacherListResponse findByTeacherIdWithTeacher(Long teacherId) {

        TeacherDetails teacherDetails = findTeacherDetailsByTeacherId(teacherId);

        return teacherDetailsMapper.toListResponse(teacherDetails.getTeacher(), teacherDetails);
    }


    private String uploadCurriculum(MultipartFile cv, Long teacherId) {
        String cvPath = "teachers/" + teacherId + "/cv.pdf";

        fileUseCase.uploadImage(
                cvPath,
                cv.getOriginalFilename(),
                cv
        );

        return cvPath;
    }

    private Teacher findTeacherById(Long id) {
        return teacherRepositoryPort.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Profesor no existe"));
    }

    private TeacherDetails findTeacherDetailsByTeacherId(Long teacherId) {
        return teacherDetailsRepositoryPort.findByTeacher_Id(teacherId)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher details not found"));
    }

    @Override
    public InputStream downloadCv(Long teacherId) {

        TeacherDetails teacherDetails = findTeacherDetailsByTeacherId(teacherId);

        if (teacherDetails.getCurriculum() == null || teacherDetails.getCurriculum().isBlank()) {
            throw new ResourceNotFoundException("CV no encontrado");
        }

        return fileUseCase.getFile(
                new FileDownloadRequest(
                        teacherDetails.getCurriculum(),
                        "cv.pdf"
                )
        );
    }
}
