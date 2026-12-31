package com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.mapper;

import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.mapper.UserPersistenceMapper;
import com.colegio.gestionescolar.modules.teacher.domain.model.Teacher;
import com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.entity.TeacherEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TeacherPersistenceMapper {

    private final UserPersistenceMapper userPersistenceMapper;

    public TeacherEntity toEntity(Teacher teacher) {
        return TeacherEntity.builder()
                .id(teacher.getId())
                .code(teacher.getCode())
                .user(userPersistenceMapper.toEntity(teacher.getUser()))
                .firstName(teacher.getFirstName())
                .middleName(teacher.getMiddleName())
                .paternalLastName(teacher.getPaternalLastName())
                .maternalLastName(teacher.getMaternalLastName())
                .dni(teacher.getDni())
                .birthDate(teacher.getBirthDate())
                .gender(teacher.getGender())
                .maritalStatus(teacher.getMaritalStatus())
                .phone(teacher.getPhone())
                .address(teacher.getAddress())
                .specialty(teacher.getSpecialty())
                .academicDegree(teacher.getAcademicDegree())
                .professionalLicenseNumber(teacher.getProfessionalLicenseNumber())
                .photo(teacher.getPhoto())
                .status(teacher.getStatus())
                .createdAt(teacher.getCreatedAt())
                .updatedAt(teacher.getUpdatedAt())
                .build();
    }

    public Teacher toDomain(TeacherEntity entity) {
        return Teacher.builder()
                .id(entity.getId())
                .code(entity.getCode())
                .user(userPersistenceMapper.toDomain(entity.getUser()))
                .firstName(entity.getFirstName())
                .middleName(entity.getMiddleName())
                .paternalLastName(entity.getPaternalLastName())
                .maternalLastName(entity.getMaternalLastName())
                .dni(entity.getDni())
                .birthDate(entity.getBirthDate())
                .gender(entity.getGender())
                .maritalStatus(entity.getMaritalStatus())
                .phone(entity.getPhone())
                .address(entity.getAddress())
                .specialty(entity.getSpecialty())
                .academicDegree(entity.getAcademicDegree())
                .professionalLicenseNumber(entity.getProfessionalLicenseNumber())
                .photo(entity.getPhoto())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}