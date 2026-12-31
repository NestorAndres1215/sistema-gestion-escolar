package com.colegio.gestionescolar.modules.teacher.domain.port.usecase;

import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_observation.CreateTeacherObservationRequest;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_observation.TeacherObservationResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;

public interface TeacherObservationUseCase {

    TeacherObservationResponse findByTeacher_Id(Long id);

    TeacherObservationResponse findById(Long id);

    TeacherObservationResponse save (CreateTeacherObservationRequest createTeacherObservationRequest);

    Page<TeacherObservationResponse> findByFilters(String teacherCode, LocalDate startDate, LocalDate endDate, Pageable pageable);

}