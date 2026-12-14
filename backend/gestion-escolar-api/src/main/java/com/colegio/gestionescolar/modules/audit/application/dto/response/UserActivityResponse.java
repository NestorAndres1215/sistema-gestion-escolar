package com.colegio.gestionescolar.modules.audit.application.dto.response;

import java.time.LocalDate;
import java.time.LocalTime;

public record UserActivityResponse (
        Long id,
        String action,
        String detail,
        String module,
        LocalDate date,
        LocalTime time,
        String status,
        String username,
        String email
){
}
