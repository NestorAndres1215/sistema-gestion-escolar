package com.colegio.gestionescolar.modules.teacher.application.dto.teacher;

import com.colegio.gestionescolar.shared.enums.StatusEnum;

public record TeacherListResponse(

        Long id,
        String code,
        String email,
        String username,

        String name,
        String lastName,

        String firstName,
        String middleName,
        String paternalLastName,
        String maternalLastName,

        String dni,
        String birthDate,
        String gender,
        String maritalStatus,

        String phone,
        String address,

        String specialty,
        String academicDegree,
        String professionalLicenseNumber,

        String university,
        String graduationDate,
        Integer yearsOfExperience,
        String curriculum,
        String notes,

        String photo,
        StatusEnum status
) {
}