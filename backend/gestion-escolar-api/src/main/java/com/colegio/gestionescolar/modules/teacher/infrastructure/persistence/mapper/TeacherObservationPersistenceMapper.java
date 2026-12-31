package com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.mapper;

import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.mapper.UserPersistenceMapper;
import com.colegio.gestionescolar.modules.teacher.domain.model.TeacherObservation;
import com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.entity.TeacherObservationEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TeacherObservationPersistenceMapper {

    private final TeacherPersistenceMapper teacherPersistenceMapper;
    private final UserPersistenceMapper userPersistenceMapper;

    public TeacherObservationEntity toEntity(TeacherObservation teacherObservation) {
        return TeacherObservationEntity.builder()
                .id(teacherObservation.getId())
                .teacher(teacherPersistenceMapper.toEntity(teacherObservation.getTeacher()))
                .observer(userPersistenceMapper.toEntity(teacherObservation.getObserver()))
                .title(teacherObservation.getTitle())
                .description(teacherObservation.getDescription())
                .observationDate(teacherObservation.getObservationDate())
                .createdAt(teacherObservation.getCreatedAt())
                .updatedAt(teacherObservation.getUpdatedAt())
                .build();
    }

    public TeacherObservation toDomain(TeacherObservationEntity entity) {
        return TeacherObservation.builder()
                .id(entity.getId())
                .teacher(teacherPersistenceMapper.toDomain(entity.getTeacher()))
                .observer(userPersistenceMapper.toDomain(entity.getObserver()))
                .title(entity.getTitle())
                .description(entity.getDescription())
                .observationDate(entity.getObservationDate())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}