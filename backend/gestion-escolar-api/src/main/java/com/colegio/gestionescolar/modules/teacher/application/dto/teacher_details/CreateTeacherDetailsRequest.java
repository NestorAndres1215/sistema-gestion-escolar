package com.colegio.gestionescolar.modules.teacher.application.dto.teacher_details;

import java.time.LocalDate;

public record CreateTeacherDetailsRequest(
        String university,
        LocalDate graduationDate,
        Integer yearsOfExperience,
        String notes
) {
}