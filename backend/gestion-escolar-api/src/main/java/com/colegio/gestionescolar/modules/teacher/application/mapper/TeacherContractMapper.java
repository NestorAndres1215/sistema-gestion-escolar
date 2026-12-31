package com.colegio.gestionescolar.modules.teacher.application.mapper;

import com.colegio.gestionescolar.modules.teacher.application.dto.teacher.TeacherRequest;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_contract.CreateTeacherContractRequest;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_contract.TeacherContractResponse;
import com.colegio.gestionescolar.modules.teacher.domain.model.Teacher;
import com.colegio.gestionescolar.modules.teacher.domain.model.TeacherContract;
import com.colegio.gestionescolar.shared.enums.StatusEnum;
import org.springframework.stereotype.Component;
import static com.colegio.gestionescolar.shared.utils.StringUtils.joinNames;
import java.time.LocalDateTime;

@Component
public class TeacherContractMapper {

    public TeacherContract toDomain(CreateTeacherContractRequest request, Teacher teacher) {

        return TeacherContract.builder()
                .teacher(teacher)
                .contractType(request.contractType())
                .startDate(request.startDate())
                .endDate(request.endDate())
                .position(request.position())
                .weeklyHours(request.weeklyHours())
                .salary(request.salary())
                .status(StatusEnum.ACTIVE)
                .createdAt(LocalDateTime.now())
                .build();
    }

    public TeacherContractResponse toResponse(TeacherContract domain) {

        if (domain == null) {
            return null;
        }

        Teacher teacher = domain.getTeacher();

        return new TeacherContractResponse(
                domain.getId(),
                teacher.getCode(),
                joinNames(teacher.getFirstName(), teacher.getMiddleName()),
                joinNames(teacher.getPaternalLastName(), teacher.getMaternalLastName()),
                domain.getContractType(),
                domain.getStartDate(),
                domain.getEndDate(),
                domain.getPosition(),
                domain.getWeeklyHours(),
                domain.getSalary(),
                domain.getStatus()
        );
    }

    public TeacherContract toTeacherContract(CreateTeacherContractRequest request) {
        return TeacherContract.builder()
                .contractType(request.contractType())
                .startDate(request.startDate())
                .endDate(request.endDate())
                .position(request.position())
                .weeklyHours(request.weeklyHours())
                .salary(request.salary())
                .status(StatusEnum.ACTIVE)
                .createdAt(LocalDateTime.now())
                .build();
    }

    public void updateDomain(
            CreateTeacherContractRequest request,
            TeacherContract teacherContract
    ) {
        teacherContract.setContractType(request.contractType());
        teacherContract.setStartDate(request.startDate());
        teacherContract.setEndDate(request.endDate());
    }
}