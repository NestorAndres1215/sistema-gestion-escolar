package com.colegio.gestionescolar.modules.teacher.domain.port.repository;

import com.colegio.gestionescolar.modules.teacher.domain.model.TeacherDetails;

import java.util.Optional;

public interface TeacherDetailsRepositoryPort {

    Optional<TeacherDetails> findByTeacher_Id(Long id);

    Optional<TeacherDetails> findById(Long id);

    TeacherDetails save (TeacherDetails teacherDetails);

    Optional<TeacherDetails> findByTeacherIdWithTeacher(Long teacherId);
}