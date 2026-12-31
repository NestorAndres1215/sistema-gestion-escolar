package com.colegio.gestionescolar.modules.teacher.domain.model;

import com.colegio.gestionescolar.shared.enums.StatusEnum;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeacherContract {

    private Long id;
    private Teacher teacher;
    private String contractType;
    private LocalDate startDate;
    private LocalDate endDate;
    private String position;
    private Integer weeklyHours;
    private BigDecimal salary;
    private StatusEnum status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}