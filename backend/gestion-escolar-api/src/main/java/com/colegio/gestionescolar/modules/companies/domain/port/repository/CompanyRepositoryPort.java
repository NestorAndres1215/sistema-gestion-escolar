package com.colegio.gestionescolar.modules.companies.domain.port.repository;

import com.colegio.gestionescolar.modules.companies.domain.model.Company;

import java.util.List;
import java.util.Optional;

public interface CompanyRepositoryPort {

    Optional<Company> findByEmail(String email);

    Optional<Company> findByCode(String code);

    List<Company> findByStatus(Long status);

    List<Company> findAll();

    Optional<Company> findById(Long id);

    Company save (Company company);

    boolean existsByEmail(String email);

    boolean existsByCode(String code);

    boolean existsByTaxId(String taxId);

}
