package com.colegio.gestionescolar.modules.teacher.application.service;

import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_contract.CreateTeacherContractRequest;
import com.colegio.gestionescolar.modules.teacher.application.dto.teacher_contract.TeacherContractResponse;
import com.colegio.gestionescolar.modules.teacher.application.mapper.TeacherContractMapper;
import com.colegio.gestionescolar.modules.teacher.application.validator.TeacherContractValidator;
import com.colegio.gestionescolar.modules.teacher.domain.model.Teacher;
import com.colegio.gestionescolar.modules.teacher.domain.model.TeacherContract;
import com.colegio.gestionescolar.modules.teacher.domain.port.repository.TeacherContractRepositoryPort;
import com.colegio.gestionescolar.modules.teacher.domain.port.repository.TeacherRepositoryPort;
import com.colegio.gestionescolar.modules.teacher.domain.port.usecase.TeacherContractUseCase;
import com.colegio.gestionescolar.shared.enums.StatusEnum;
import com.colegio.gestionescolar.shared.exception.general.BusinessException;
import com.colegio.gestionescolar.shared.exception.general.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class TeacherContractService implements TeacherContractUseCase {

    private final TeacherContractRepositoryPort teacherContractRepositoryPort;
    private final TeacherRepositoryPort teacherRepositoryPort;
    private final TeacherContractValidator teacherContractValidator;
    private final TeacherContractMapper teacherContractMapper;

    @Override
    public TeacherContractResponse create(CreateTeacherContractRequest teacherContract, Long teacherId) {
        Teacher teacher = findByTeacherId(teacherId);

        teacherContractValidator.validateContract(
                teacherContract.contractType(),
                teacherContract.startDate(),
                teacherContract.endDate()
        );

        TeacherContract contract = teacherContractMapper.toDomain(teacherContract, teacher);

        return teacherContractMapper.toResponse(
                teacherContractRepositoryPort.save(contract)
        );
    }

    @Override
    public TeacherContractResponse update(
            CreateTeacherContractRequest teacherContract,
            Long id
    ) {
        TeacherContract contract = findByTeacherContractId(id);

        teacherContractValidator.validateContract(
                teacherContract.contractType(),
                teacherContract.startDate(),
                teacherContract.endDate()
        );

        teacherContractMapper.updateDomain(teacherContract, contract);

        return teacherContractMapper.toResponse(
                teacherContractRepositoryPort.save(contract)
        );
    }

    @Override
    public void activate(Long id) {
        TeacherContract teacherContract = findByTeacherContractId(id);
        teacherContract.setStatus(StatusEnum.ACTIVE);
        teacherContractRepositoryPort.save(teacherContract);
    }

    @Override
    public void deactivate(Long id) {
        TeacherContract teacherContract = findByTeacherContractId(id);
        teacherContract.setStatus(StatusEnum.INACTIVE);
        teacherContractRepositoryPort.save(teacherContract);
    }

    @Override
    public Page<TeacherContractResponse> findWithFilters(
            String teacherCode,
            LocalDate startDate,
            LocalDate endDate,
            int page,
            int size,
            String sort
    ) {
        Sort.Direction direction = switch (sort.toLowerCase()) {
            case "asc" -> Sort.Direction.ASC;
            case "desc" -> Sort.Direction.DESC;
            default -> throw new BusinessException("El ordenamiento debe ser 'asc' o 'desc'");
        };

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(direction, "endDate")
        );

        return teacherContractRepositoryPort
                .findWithFilters(teacherCode, startDate, endDate, pageable)
                .map(teacherContractMapper::toResponse);
    }

    @Override
    public TeacherContractResponse findById(Long id) {
        return teacherContractRepositoryPort.findById(id)
                .map(teacherContractMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Contrato de profesor no encontrado"));
    }

    private TeacherContract findByTeacherContractId(Long id) {
        return teacherContractRepositoryPort.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrato de profesor no encontrado"));
    }

    private Teacher findByTeacherId(Long id) {
        return teacherRepositoryPort.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Profesor no encontrado"));
    }
}