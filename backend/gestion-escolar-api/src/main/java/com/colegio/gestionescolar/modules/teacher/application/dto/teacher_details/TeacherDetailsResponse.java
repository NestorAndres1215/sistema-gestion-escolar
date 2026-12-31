package com.colegio.gestionescolar.modules.teacher.application.dto.teacher_details;

import java.time.LocalDate;

public record TeacherDetailsResponse(
        Long id,
        Long teacherId,
        String university,
        LocalDate graduationDate,
        Integer yearsOfExperience,
        String curriculum,
        String notes
) {
}