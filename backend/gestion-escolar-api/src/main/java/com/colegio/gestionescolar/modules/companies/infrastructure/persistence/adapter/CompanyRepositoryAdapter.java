package com.colegio.gestionescolar.modules.companies.infrastructure.persistence.adapter;

import com.colegio.gestionescolar.modules.companies.domain.model.Company;
import com.colegio.gestionescolar.modules.companies.domain.port.repository.CompanyRepositoryPort;
import com.colegio.gestionescolar.modules.companies.infrastructure.persistence.entity.CompanyEntity;
import com.colegio.gestionescolar.modules.companies.infrastructure.persistence.mapper.CompanyPersistenceMapper;
import com.colegio.gestionescolar.modules.companies.infrastructure.persistence.repository.JpaCompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CompanyRepositoryAdapter implements CompanyRepositoryPort {

    private final JpaCompanyRepository jpaCompanyRepository;
    private final CompanyPersistenceMapper companyPersistenceMapper;

    @Override
    public Optional<Company> findByEmail(String email) {
        return jpaCompanyRepository.findByEmail(email)
                .map(companyPersistenceMapper::toDomain);
    }

    @Override
    public Optional<Company> findByCode(String code) {
        return jpaCompanyRepository.findByCode(code)
                .map(companyPersistenceMapper::toDomain);
    }

    @Override
    public List<Company> findByStatus(Long status) {
        return jpaCompanyRepository.findByStatus(status)
                .stream()
                .map(companyPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<Company> findAll() {
        return jpaCompanyRepository.findAll()
                .stream()
                .map(companyPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Company> findById(Long id) {
        return jpaCompanyRepository.findById(id)
                .map(companyPersistenceMapper::toDomain);
    }

    @Override
    public Company save(Company company) {
        CompanyEntity entity = companyPersistenceMapper.toEntity(company);
        CompanyEntity savedEntity = jpaCompanyRepository.save(entity);
        return companyPersistenceMapper.toDomain(savedEntity);
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaCompanyRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByCode(String code) {
        return jpaCompanyRepository.existsByCode(code);
    }

    @Override
    public boolean existsByTaxId(String taxId) {
        return jpaCompanyRepository.existsByTaxId(taxId);
    }
}
