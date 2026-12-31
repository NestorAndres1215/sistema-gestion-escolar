package com.colegio.gestionescolar.modules.teacher.domain.port.repository;

import com.colegio.gestionescolar.modules.teacher.domain.model.Teacher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface TeacherRepositoryPort {

    Optional<Teacher> findById(Long id);

    Optional<Teacher> findByCode(String code);

    Page<Teacher> findByAllStatus(String status, String search, Pageable pageable);

    List<Teacher> search(String search, int limit);

    List<Teacher> findRandom(int limit);

    Teacher save (Teacher teacher);

    boolean existsByProfessionalLicenseNumber(String professionalLicenseNumber);

    boolean existsByDni(String dni);

    boolean existsByPhone(String phone);

    boolean existsByCode(String code);
}
