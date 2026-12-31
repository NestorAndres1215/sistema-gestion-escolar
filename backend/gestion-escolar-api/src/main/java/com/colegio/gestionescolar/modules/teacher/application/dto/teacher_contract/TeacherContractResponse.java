package com.colegio.gestionescolar.modules.teacher.application.dto.teacher_contract;
import com.colegio.gestionescolar.shared.enums.StatusEnum;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TeacherContractResponse (
        Long id,
        String code,
        String name,
        String lastName,
        String contractType,
        LocalDate startDate,
        LocalDate endDate,
        String position,
        Integer weeklyHours,
        BigDecimal salary,
        StatusEnum status
){
}