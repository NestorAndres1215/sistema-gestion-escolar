package com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.mapper;

import com.colegio.gestionescolar.modules.teacher.domain.model.TeacherDetails;
import com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.entity.TeacherDetailsEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TeacherDetailsPersistenceMapper {

    private final TeacherPersistenceMapper teacherPersistenceMapper;

    public TeacherDetailsEntity toEntity(TeacherDetails teacherDetails) {
        return TeacherDetailsEntity.builder()
                .id(teacherDetails.getId())
                .teacher(teacherPersistenceMapper.toEntity(teacherDetails.getTeacher()))
                .university(teacherDetails.getUniversity())
                .graduationDate(teacherDetails.getGraduationDate())
                .yearsOfExperience(teacherDetails.getYearsOfExperience())
                .curriculum(teacherDetails.getCurriculum())
                .notes(teacherDetails.getNotes())
                .createdAt(teacherDetails.getCreatedAt())
                .updatedAt(teacherDetails.getUpdatedAt())
                .build();
    }

    public TeacherDetails toDomain(TeacherDetailsEntity entity) {
        return TeacherDetails.builder()
                .id(entity.getId())
                .teacher(teacherPersistenceMapper.toDomain(entity.getTeacher()))
                .university(entity.getUniversity())
                .graduationDate(entity.getGraduationDate())
                .yearsOfExperience(entity.getYearsOfExperience())
                .curriculum(entity.getCurriculum())
                .notes(entity.getNotes())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}