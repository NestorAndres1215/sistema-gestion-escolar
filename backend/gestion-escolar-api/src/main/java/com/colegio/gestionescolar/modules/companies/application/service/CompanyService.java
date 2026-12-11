package com.colegio.gestionescolar.modules.companies.application.service;

import com.colegio.gestionescolar.modules.companies.application.dto.request.CompanyRequest;
import com.colegio.gestionescolar.modules.companies.application.dto.response.CompanyResponse;
import com.colegio.gestionescolar.modules.companies.application.mapper.CompanyMapper;
import com.colegio.gestionescolar.modules.companies.application.validator.CompanyValidator;
import com.colegio.gestionescolar.modules.companies.domain.model.Company;
import com.colegio.gestionescolar.modules.companies.domain.port.repository.CompanyRepositoryPort;
import com.colegio.gestionescolar.modules.companies.domain.port.usecase.CompanyUseCase;
import com.colegio.gestionescolar.modules.file.domain.port.usecase.FileUseCase;
import com.colegio.gestionescolar.shared.exception.general.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class CompanyService implements CompanyUseCase {

    private final CompanyRepositoryPort companyRepositoryPort;
    private final CompanyMapper companyMapper;
    private final CompanyValidator companyValidator;
    private final FileUseCase fileUseCase;

    @Override
    public CompanyResponse findById(Long id) {
        return companyMapper.toResponse(findCompanyById(id));
    }

    @Override
    public CompanyResponse findByCode(String code) {
        return companyMapper.toResponse(findCompanyByCode(code));
    }

    @Override
    public CompanyResponse save(MultipartFile logo, CompanyRequest companyRequest) {

        companyValidator.validateForCreate(companyRequest);

        Company company = companyMapper.toDomain(companyRequest);

        Company savedCompany = companyRepositoryPort.save(company);

        String logoPath = "companies/" + savedCompany.getId() + "/logo.webp";

        fileUseCase.uploadImage(
                logoPath,
                logo.getOriginalFilename(),
                logo
        );

        savedCompany.setLogoUrl(logoPath);

        savedCompany = companyRepositoryPort.save(savedCompany);

        return companyMapper.toResponse(savedCompany);
    }

    @Override
    public CompanyResponse update(Long id, MultipartFile logo, CompanyRequest companyRequest) {

        Company existing = findCompanyById(id);

        companyValidator.validateForUpdate(existing, companyRequest);

        companyMapper.updateDomain(existing, companyRequest);

        if (logo != null && !logo.isEmpty()) {

            String logoPath = "companies/" + existing.getId() + "/logo.webp";

            fileUseCase.updateImage(
                    logoPath,
                    logo.getOriginalFilename(),
                    logo
            );

            existing.setLogoUrl(logoPath);
        }

        Company updatedCompany = companyRepositoryPort.save(existing);

        return companyMapper.toResponse(updatedCompany);
    }

    private Company findCompanyById(Long id) {
        return companyRepositoryPort.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada"));
    }

    private Company findCompanyByCode(String code) {
        return companyRepositoryPort.findByCode(code)
                .orElseThrow(() -> new ResourceNotFoundException("Empresa no encontrada"));
    }


}
