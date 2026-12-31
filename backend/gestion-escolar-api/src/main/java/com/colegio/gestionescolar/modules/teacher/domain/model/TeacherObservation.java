package com.colegio.gestionescolar.modules.teacher.domain.model;

import com.colegio.gestionescolar.modules.auth.domain.model.User;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeacherObservation {

    private Long id;
    private Teacher teacher;
    private User observer;
    private String title;
    private String description;
    private LocalDate observationDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}