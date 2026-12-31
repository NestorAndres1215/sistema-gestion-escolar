package com.colegio.gestionescolar.modules.teacher.application.mapper;

import com.colegio.gestionescolar.modules.auth.application.dto.response.UserResponse;
import com.colegio.gestionescolar.modules.auth.application.mapper.UserMapper;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher.UpdateTeacherRequest;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_details.CreateTeacherDetailsRequest;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher.CreateTeacherRequest;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher.TeacherRequest;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher.TeacherResponse;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_contract.CreateTeacherContractRequest;
import com.colegio.gestionescolar.modules.teacher.domain.model.Teacher;
import com.colegio.gestionescolar.modules.teacher.domain.model.TeacherContract;
import com.colegio.gestionescolar.shared.enums.StatusEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Objects;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class TeacherMapper {

    private final UserMapper userMapper;

    public TeacherResponse toResponse(Teacher teacher) {

        return new TeacherResponse(
                teacher.getId(),
                teacher.getCode(),
                join(teacher.getFirstName(), teacher.getMiddleName()),
                join(teacher.getPaternalLastName(), teacher.getMaternalLastName()),
                teacher.getDni(),
                teacher.getPhoto()
        );
    }

    private String join(String... values) {
        return Arrays.stream(values)
                .filter(Objects::nonNull)
                .filter(value -> !value.isBlank())
                .collect(Collectors.joining(" "));
    }


    public CreateTeacherRequest toCreateRequest(TeacherRequest request) {
        return new CreateTeacherRequest(
                request.firstName(),
                request.middleName(),
                request.paternalLastName(),
                request.maternalLastName(),
                request.dni(),
                request.birthDate(),
                request.gender(),
                request.maritalStatus(),
                request.phone(),
                request.address(),
                request.specialty(),
                request.academicDegree(),
                request.professionalLicenseNumber()
        );
    }

    public void updateDomain(UpdateTeacherRequest request, Teacher teacher) {

        teacher.setFirstName(request.firstName());
        teacher.setMiddleName(request.middleName());
        teacher.setPaternalLastName(request.paternalLastName());
        teacher.setMaternalLastName(request.maternalLastName());
        teacher.setDni(request.dni());
        teacher.setBirthDate(request.birthDate());
        teacher.setGender(request.gender());
        teacher.setMaritalStatus(request.maritalStatus());
        teacher.setPhone(request.phone());
        teacher.setAddress(request.address());
        teacher.setSpecialty(request.specialty());
        teacher.setAcademicDegree(request.academicDegree());
        teacher.setProfessionalLicenseNumber(request.professionalLicenseNumber());
    }

    public Teacher toDomain(CreateTeacherRequest request, UserResponse user, String code) {
        return Teacher.builder()
                .code(code)
                .user(userMapper.toDomain(user))
                .firstName(request.firstName())
                .middleName(request.middleName())
                .paternalLastName(request.paternalLastName())
                .maternalLastName(request.maternalLastName())
                .dni(request.dni())
                .birthDate(request.birthDate())
                .gender(request.gender())
                .maritalStatus(request.maritalStatus())
                .phone(request.phone())
                .address(request.address())
                .specialty(request.specialty())
                .academicDegree(request.academicDegree())
                .professionalLicenseNumber(request.professionalLicenseNumber())
                .status(StatusEnum.ACTIVE)
                .createdAt(LocalDateTime.now())
                .build();
    }


    // mapeo de teacher request al archivo create teacher contract
    public CreateTeacherContractRequest toCreateContractRequest(TeacherRequest request) {
        return new CreateTeacherContractRequest(
                request.contractType(),
                request.startDate(),
                request.endDate(),
                request.position(),
                request.weeklyHours(),
                request.salary()
        );
    }
    // mapeo de teacher request al archivo create teacher details
    public CreateTeacherDetailsRequest toCreateDetailsRequest(TeacherRequest request) {
        return new CreateTeacherDetailsRequest(
                request.university(),
                request.graduationDate(),
                request.yearsOfExperience(),
                request.notes()
        );
    }

    public CreateTeacherDetailsRequest toUpdateDetailsRequest(UpdateTeacherRequest request) {
        return new CreateTeacherDetailsRequest(
                request.university(),
                request.graduationDate(),
                request.yearsOfExperience(),
                request.notes()
        );
    }

    public CreateTeacherContractRequest toUpdateContractRequest(UpdateTeacherRequest request) {
        return new CreateTeacherContractRequest(
                request.contractType(),
                request.startDate(),
                request.endDate(),
                request.position(),
                request.weeklyHours(),
                request.salary()
        );
    }

}