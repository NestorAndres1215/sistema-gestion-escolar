package com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.adapter;

import com.colegio.gestionescolar.modules.teacher.domain.model.TeacherContract;
import com.colegio.gestionescolar.modules.teacher.domain.port.repository.TeacherContractRepositoryPort;
import com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.entity.TeacherContractEntity;
import com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.mapper.TeacherContractPersistenceMapper;
import com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.repository.JpaTeacherContractRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class TeacherContractRepositoryAdapter implements TeacherContractRepositoryPort {

    private final JpaTeacherContractRepository jpaTeacherContractRepository;
    private final TeacherContractPersistenceMapper teacherContractPersistenceMapper;


    @Override
    public Optional<TeacherContract> findByTeacher_Id(Long id) {
        return jpaTeacherContractRepository.findByTeacher_Id(id)
                .map(teacherContractPersistenceMapper::toDomain);
    }

    @Override
    public Optional<TeacherContract> findById(Long id) {
        return jpaTeacherContractRepository.findById(id)
                .map(teacherContractPersistenceMapper::toDomain);
    }

    @Override
    public TeacherContract save(TeacherContract teacherContract) {

        TeacherContractEntity entity = teacherContractPersistenceMapper.toEntity(teacherContract);

        TeacherContractEntity saved = jpaTeacherContractRepository.save(entity);

        return teacherContractPersistenceMapper.toDomain(saved);
    }

    @Override
    public Page<TeacherContract> findWithFilters(String teacherCode, LocalDate startDate, LocalDate endDate, Pageable pageable) {
        return jpaTeacherContractRepository.findAllByFilters(teacherCode,startDate,endDate,"",pageable)
                .map(teacherContractPersistenceMapper::toDomain);
    }

    @Override
    public Optional<TeacherContract> findByIdWithTeacher(Long id) {
        return jpaTeacherContractRepository.findById(id)
                .map(teacherContractPersistenceMapper::toDomain);
    }
}