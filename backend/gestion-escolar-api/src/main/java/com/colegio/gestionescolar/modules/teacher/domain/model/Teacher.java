package com.colegio.gestionescolar.modules.teacher.domain.model;

import com.colegio.gestionescolar.modules.auth.domain.model.User;
import com.colegio.gestionescolar.shared.enums.StatusEnum;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Teacher {

    private Long id;
    private String code;
    private User user;
    private String firstName;
    private String middleName;
    private String paternalLastName;
    private String maternalLastName;
    private String dni;
    private LocalDate birthDate;
    private String gender;
    private String maritalStatus;
    private String phone;
    private String address;
    private String specialty;
    private String academicDegree;
    private String professionalLicenseNumber;
    private String photo;
    private StatusEnum status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}