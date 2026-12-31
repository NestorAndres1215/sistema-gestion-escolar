package com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.adapter;

import com.colegio.gestionescolar.modules.teacher.domain.model.Teacher;
import com.colegio.gestionescolar.modules.teacher.domain.port.repository.TeacherRepositoryPort;
import com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.entity.TeacherEntity;
import com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.mapper.TeacherPersistenceMapper;
import com.colegio.gestionescolar.modules.teacher.infrastructure.persistence.repository.JpaTeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class TeacherRepositoryAdapter implements TeacherRepositoryPort {

    private final JpaTeacherRepository jpaTeacherRepository;
    private final TeacherPersistenceMapper teacherPersistenceMapper;

    @Override
    public Optional<Teacher> findById(Long id) {
        return jpaTeacherRepository.findById(id)
                .map(teacherPersistenceMapper::toDomain);
    }

    @Override
    public Optional<Teacher> findByCode(String code) {
        return jpaTeacherRepository.findByCode(code)
                .map(teacherPersistenceMapper::toDomain);
    }

    @Override
    public Page<Teacher> findByAllStatus(String status, String search, Pageable pageable) {
        return jpaTeacherRepository.findByAllStatus(status,search ,pageable)
                .map(teacherPersistenceMapper::toDomain);
    }

    @Override
    public List<Teacher> search(String search, int limit) {
        Pageable pageable = PageRequest.of(0, limit);

        return jpaTeacherRepository.searchActive(search, pageable)
                .stream()
                .map(teacherPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<Teacher> findRandom(int limit) {
        Pageable pageable = PageRequest.of(0, limit);

        return jpaTeacherRepository.findRandom(pageable)
                .stream()
                .map(teacherPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public Teacher save(Teacher teacher) {

        TeacherEntity entity = teacherPersistenceMapper.toEntity(teacher);

        TeacherEntity saved = jpaTeacherRepository.save(entity);

        return teacherPersistenceMapper.toDomain(saved);
    }

    @Override
    public boolean existsByProfessionalLicenseNumber(String professionalLicenseNumber) {
        return jpaTeacherRepository.existsByProfessionalLicenseNumber(professionalLicenseNumber);
    }

    @Override
    public boolean existsByDni(String dni) {
        return jpaTeacherRepository.existsByDni(dni);
    }

    @Override
    public boolean existsByPhone(String phone) {
        return jpaTeacherRepository.existsByPhone(phone);
    }

    @Override
    public boolean existsByCode(String code) {
        return jpaTeacherRepository.existsByCode(code);
    }
}