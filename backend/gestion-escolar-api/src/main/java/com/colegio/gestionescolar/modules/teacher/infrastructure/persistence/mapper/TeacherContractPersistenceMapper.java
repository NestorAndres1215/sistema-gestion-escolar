package com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.mapper;

import com.colegio.gestionescolar.modules.teacher.domain.model.TeacherContract;
import com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.entity.TeacherContractEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TeacherContractPersistenceMapper {

    private final TeacherPersistenceMapper teacherPersistenceMapper;

    public TeacherContractEntity toEntity(TeacherContract teacherContract) {
        return TeacherContractEntity.builder()
                .id(teacherContract.getId())
                .teacher(teacherPersistenceMapper.toEntity(teacherContract.getTeacher()))
                .contractType(teacherContract.getContractType())
                .startDate(teacherContract.getStartDate())
                .endDate(teacherContract.getEndDate())
                .position(teacherContract.getPosition())
                .weeklyHours(teacherContract.getWeeklyHours())
                .salary(teacherContract.getSalary())
                .status(teacherContract.getStatus())
                .createdAt(teacherContract.getCreatedAt())
                .updatedAt(teacherContract.getUpdatedAt())
                .build();
    }

    public TeacherContract toDomain(TeacherContractEntity entity) {
        return TeacherContract.builder()
                .id(entity.getId())
                .teacher(teacherPersistenceMapper.toDomain(entity.getTeacher()))
                .contractType(entity.getContractType())
                .startDate(entity.getStartDate())
                .endDate(entity.getEndDate())
                .position(entity.getPosition())
                .weeklyHours(entity.getWeeklyHours())
                .salary(entity.getSalary())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}