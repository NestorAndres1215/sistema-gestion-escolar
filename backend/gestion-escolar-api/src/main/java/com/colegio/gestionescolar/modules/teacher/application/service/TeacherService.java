package com.colegio.gestionescolar.modules.teacher.application.service;

import com.colegio.gestionescolar.modules.auth.application.dto.response.UserResponse;
import com.colegio.gestionescolar.modules.auth.domain.port.usecase.UserUseCase;
import com.colegio.gestionescolar.modules.file.application.dto.request.FileDownloadRequest;
import com.colegio.gestionescolar.modules.file.domain.port.usecase.FileUseCase;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher.*;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_contract.CreateTeacherContractRequest;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_details.CreateTeacherDetailsRequest;
import com.colegio.gestionescolar.modules.teacher.application.mapper.TeacherMapper;
import com.colegio.gestionescolar.modules.teacher.application.validator.TeacherValidator;
import com.colegio.gestionescolar.modules.teacher.domain.model.Teacher;
import com.colegio.gestionescolar.modules.teacher.domain.port.repository.TeacherRepositoryPort;
import com.colegio.gestionescolar.modules.teacher.domain.port.usecase.TeacherContractUseCase;
import com.colegio.gestionescolar.modules.teacher.domain.port.usecase.TeacherDetailsUseCase;
import com.colegio.gestionescolar.modules.teacher.domain.port.usecase.TeacherUseCase;
import com.colegio.gestionescolar.shared.enums.StatusEnum;
import com.colegio.gestionescolar.shared.exception.general.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.List;

@RequiredArgsConstructor
@Service
public class TeacherService implements TeacherUseCase {

    private final TeacherRepositoryPort teacherRepositoryPort;
    private final TeacherMapper teacherMapper;
    private final TeacherValidator teacherValidator;
    private final FileUseCase fileUseCase;
    private final UserUseCase userUseCase;
    private final TeacherDetailsUseCase teacherDetailsUseCase;
    private final TeacherContractUseCase teacherContractUseCase;

    @Override
    public Page<TeacherResponse> findByAllStatus(
            String status,
            String search,
            Pageable pageable
    ) {

        return teacherRepositoryPort.findByAllStatus(status, search, pageable)
                .map(teacherMapper::toResponse);
    }

    @Override
    public TeacherResponse create(
            TeacherRequest teacherRequest,
            MultipartFile foto,
            MultipartFile cv
    ) {
        teacherValidator.validateBirthDate(
                teacherRequest.birthDate(),
                teacherRequest.startDate(),
                teacherRequest.endDate()
        );

        CreateTeacherRequest createTeacherRequest =
                teacherMapper.toCreateRequest(teacherRequest);

        Teacher teacher = createTeacher(
                createTeacherRequest,
                teacherRequest.email(),
                foto
        );

        CreateTeacherDetailsRequest detailsRequest =
                teacherMapper.toCreateDetailsRequest(teacherRequest);

        teacherDetailsUseCase.create(detailsRequest, teacher.getId(), cv);

        CreateTeacherContractRequest contractRequest =
                teacherMapper.toCreateContractRequest(teacherRequest);

        teacherContractUseCase.create(contractRequest, teacher.getId());

        return teacherMapper.toResponse(teacher);
    }


    private String generateCode(String dni) {
        return "PR-" + dni;
    }

    private Teacher createTeacher(
            CreateTeacherRequest request,
            String email,
            MultipartFile foto
    ) {
        String code = generateCode(request.dni());

        UserResponse user = userUseCase.save(email, code, request.dni(), "Teacher");

        Teacher teacher = teacherMapper.toDomain(request, user, code);
        Teacher savedTeacher = teacherRepositoryPort.save(teacher);

        if (foto != null && !foto.isEmpty()) {
            savedTeacher.setPhoto(uploadPhoto(foto, savedTeacher.getId()));
            savedTeacher = teacherRepositoryPort.save(savedTeacher);
        }

        return savedTeacher;
    }

    private String uploadPhoto(MultipartFile foto, Long teacherId) {
        String photoPath = "teachers/" + teacherId + "/photo.webp";

        fileUseCase.uploadImage(
                photoPath,
                foto.getOriginalFilename(),
                foto
        );

        return photoPath;
    }

    @Override
    public TeacherResponse update(
            UpdateTeacherRequest teacherRequest,
            Long id,
            MultipartFile foto,
            MultipartFile cv
    ) {
        Teacher teacher = findTeacherById(id);

        teacherValidator.validateUpdate(teacherRequest, teacher);
        teacherMapper.updateDomain(teacherRequest, teacher);

        if (foto != null && !foto.isEmpty()) {
            String photoPath = "teachers/" + teacher.getId() + "/photo.webp";

            fileUseCase.updateImage(
                    photoPath,
                    foto.getOriginalFilename(),
                    foto
            );

            teacher.setPhoto(photoPath);
        }

        Teacher teacherSaved = teacherRepositoryPort.save(teacher);

        CreateTeacherDetailsRequest detailsRequest =
                teacherMapper.toUpdateDetailsRequest(teacherRequest);

        teacherDetailsUseCase.update(
                detailsRequest,
                teacherSaved.getId(),
                cv
        );

        CreateTeacherContractRequest contractRequest =
                teacherMapper.toUpdateContractRequest(teacherRequest);

        teacherContractUseCase.update(
                contractRequest,
                teacherSaved.getId()
        );

        return teacherMapper.toResponse(teacherSaved);
    }

    @Override
    public List<TeacherResponse> search(String search) {
        return (search == null || search.isBlank()
                ? teacherRepositoryPort.findRandom(5)
                : teacherRepositoryPort.search(search.trim(), 5))
                .stream()
                .map(teacherMapper::toResponse)
                .toList();
    }

    @Override
    public void activate(Long id) {
        Teacher teacher = findTeacherById(id);
        teacher.setStatus(StatusEnum.ACTIVE);
        teacherRepositoryPort.save(teacher);
    }

    @Override
    public void deactivate(Long id) {
        Teacher teacher = findTeacherById(id);
        teacher.setStatus(StatusEnum.INACTIVE);
        teacherRepositoryPort.save(teacher);
    }


    private Teacher findTeacherById(Long id) {
        return teacherRepositoryPort.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Profesor no existe"));
    }

    @Override
    public InputStream downloadPhoto(Long teacherId) {
        Teacher teacher = findTeacherById(teacherId);

        if (teacher.getPhoto() == null || teacher.getPhoto().isBlank()) {
            throw new ResourceNotFoundException("Teacher photo not found");
        }

        return fileUseCase.getFile(
                new FileDownloadRequest(
                        teacher.getPhoto(),
                        "photo.webp"
                )
        );
    }

}
