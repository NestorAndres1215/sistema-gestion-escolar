package com.colegio.gestionescolar.modules.teacher.application.validator;


import com.colegio.gestionescolar.modules.teacher.application.dto.teacher.CreateTeacherRequest;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher.UpdateTeacherRequest;
import com.colegio.gestionescolar.modules.teacher.domain.model.Teacher;
import com.colegio.gestionescolar.modules.teacher.domain.port.repository.TeacherRepositoryPort;
import com.colegio.gestionescolar.shared.exception.general.BusinessException;
import com.colegio.gestionescolar.shared.exception.general.ResourceAlreadyExistsException;
import com.colegio.gestionescolar.shared.utils.ValidationUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;


@Component
@RequiredArgsConstructor
public class TeacherValidator {

    private final TeacherRepositoryPort teacherRepositoryPort;

    public void validateBirthDate(LocalDate birthDate, LocalDate startDate, LocalDate endDate) {

        if (birthDate.isAfter(LocalDate.now().minusYears(18))) {
            throw new BusinessException("El profesor debe tener al menos 18 años");
        }

        if (!birthDate.isBefore(startDate)) {
            throw new BusinessException("La fecha de nacimiento debe ser anterior a la fecha de inicio");
        }

        if (endDate != null && !birthDate.isBefore(endDate)) {
            throw new BusinessException("La fecha de nacimiento debe ser anterior a la fecha de finalización");
        }
    }

    public void validate(CreateTeacherRequest request, String code) {

        ValidationUtils.validateGender(request.gender());
        ValidationUtils.validateAge(request.birthDate());
        ValidationUtils.validateMaritalStatus(request.maritalStatus());
        ValidationUtils.validateAcademicDegree(request.academicDegree());

        if (teacherRepositoryPort.existsByDni(request.dni())) {
            throw new ResourceAlreadyExistsException("El DNI ya está registrado");
        }

        if (teacherRepositoryPort.existsByPhone(request.phone())) {
            throw new ResourceAlreadyExistsException("El teléfono ya está registrado");
        }

        if (teacherRepositoryPort.existsByCode(code)) {
            throw new ResourceAlreadyExistsException("El código del profesor ya está registrado");
        }

        String licenseNumber = request.professionalLicenseNumber();

        if (licenseNumber != null && !licenseNumber.isBlank()
                && teacherRepositoryPort.existsByProfessionalLicenseNumber(licenseNumber)) {
            throw new ResourceAlreadyExistsException("El número de colegiatura ya está registrado");
        }
    }


    public void validateUpdate(UpdateTeacherRequest request, Teacher teacher) {

        ValidationUtils.validateGender(request.gender());
        ValidationUtils.validateAge(request.birthDate());
        ValidationUtils.validateMaritalStatus(request.maritalStatus());
        ValidationUtils.validateAcademicDegree(request.academicDegree());

        if (!teacher.getDni().equals(request.dni())
                && teacherRepositoryPort.existsByDni(request.dni())) {
            throw new ResourceAlreadyExistsException("El DNI ya está registrado");
        }

        if (!teacher.getPhone().equals(request.phone())
                && teacherRepositoryPort.existsByPhone(request.phone())) {
            throw new ResourceAlreadyExistsException("El teléfono ya está registrado");
        }

        String licenseNumber = request.professionalLicenseNumber();

        if (licenseNumber != null && !licenseNumber.isBlank()
                && !licenseNumber.equals(teacher.getProfessionalLicenseNumber())
                && teacherRepositoryPort.existsByProfessionalLicenseNumber(licenseNumber)) {
            throw new ResourceAlreadyExistsException("El número de colegiatura ya está registrado");
        }
    }
}