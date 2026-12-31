package com.colegio.gestionescolar.modules.teacher.application.validator;

import com.colegio.gestionescolar.shared.exception.general.BusinessException;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Set;

@Component
public class TeacherContractValidator {

    private static final Set<String> CONTRACT_TYPES = Set.of(
            "Tiempo completo",
            "Tiempo parcial",
            "Por horas",
            "Temporal"
    );

    public void validateContract(String contractType, LocalDate startDate, LocalDate endDate) {
        if (!CONTRACT_TYPES.contains(contractType)) {
            throw new BusinessException("El tipo de contrato no es válido");
        }

        if (endDate != null && !endDate.isAfter(startDate)) {
            throw new BusinessException("La fecha de finalización debe ser posterior a la fecha de inicio");
        }
    }
}