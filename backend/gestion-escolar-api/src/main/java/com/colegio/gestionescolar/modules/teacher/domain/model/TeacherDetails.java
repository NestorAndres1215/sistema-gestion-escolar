package com.colegio.gestionescolar.modules.teacher.domain.model;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeacherDetails {

    private Long id;
    private Teacher teacher;
    private String university;
    private LocalDate graduationDate;
    private Integer yearsOfExperience;
    private String curriculum;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}