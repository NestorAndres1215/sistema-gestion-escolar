package com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.adapter;

import com.colegio.gestionescolar.modules.teacher.domain.model.TeacherDetails;
import com.colegio.gestionescolar.modules.teacher.domain.port.repository.TeacherDetailsRepositoryPort;
import com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.entity.TeacherDetailsEntity;
import com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.mapper.TeacherDetailsPersistenceMapper;
import com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.repository.JpaTeacherDetailsRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class TeacherDetailsRepositoryAdapter implements TeacherDetailsRepositoryPort {

    private final JpaTeacherDetailsRepository jpaTeacherDetailsRepository;
    private final TeacherDetailsPersistenceMapper teacherDetailsPersistenceMapper;


    @Override
    public Optional<TeacherDetails> findByTeacher_Id(Long id) {
        return jpaTeacherDetailsRepository.findByTeacher_Id(id)
                .map(teacherDetailsPersistenceMapper::toDomain);
    }

    @Override
    public Optional<TeacherDetails> findById(Long id) {
        return jpaTeacherDetailsRepository.findById(id)
                .map(teacherDetailsPersistenceMapper::toDomain);
    }

    @Override
    public TeacherDetails save(TeacherDetails teacherDetails) {

        TeacherDetailsEntity entity = teacherDetailsPersistenceMapper.toEntity(teacherDetails);

        TeacherDetailsEntity saved = jpaTeacherDetailsRepository.save(entity);

        return teacherDetailsPersistenceMapper.toDomain(saved);
    }


    @Override
    public Optional<TeacherDetails> findByTeacherIdWithTeacher(Long teacherId) {
        return jpaTeacherDetailsRepository.findByTeacherIdWithTeacher(teacherId)
                .map(teacherDetailsPersistenceMapper::toDomain);
    }
}