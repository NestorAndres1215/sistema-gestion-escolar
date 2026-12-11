package com.colegio.gestionescolar.modules.companies.domain.port.usecase;

import com.colegio.gestionescolar.modules.companies.application.dto.request.CompanyRequest;
import com.colegio.gestionescolar.modules.companies.application.dto.response.CompanyResponse;
import org.springframework.web.multipart.MultipartFile;

public interface CompanyUseCase {

    CompanyResponse findById(Long id);

    CompanyResponse findByCode(String code);

    CompanyResponse save(MultipartFile logo, CompanyRequest companyRequest);

    CompanyResponse update (Long id, MultipartFile logo, CompanyRequest companyRequest);

}
