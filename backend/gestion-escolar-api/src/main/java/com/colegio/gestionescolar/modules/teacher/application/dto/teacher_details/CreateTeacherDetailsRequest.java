package com.colegio.gestionescolar.modules.teacher.application.dto.teacher;

import java.time.LocalDate;

public record CreateTeacherDetailsRequest(

        String specialty,

        String academicDegree,

        String professionalLicenseNumber,

        String university,

        LocalDate graduationDate,

        Integer yearsOfExperience,

        String notes

) {
}