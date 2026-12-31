package com.colegio.gestionescolar.modules.teacher.domain.port.usecase;

import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_contract.CreateTeacherContractRequest;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_contract.TeacherContractResponse;
import org.springframework.data.domain.Page;

import java.time.LocalDate;

public interface TeacherContractUseCase {

    TeacherContractResponse create(CreateTeacherContractRequest teacherContract, Long teacherId);

    TeacherContractResponse update(CreateTeacherContractRequest teacherContract, Long teacherId);

    void activate(Long id);

    void deactivate(Long id);

    Page<TeacherContractResponse> findWithFilters(
            String teacherCode,
            LocalDate startDate,
            LocalDate endDate,
            int page,
            int size,
            String sort
    );

    TeacherContractResponse findById(Long id);
}