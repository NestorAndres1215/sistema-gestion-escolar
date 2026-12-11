package com.colegio.gestionescolar.modules.companies.infrastructure.persistence.repository;

import com.colegio.gestionescolar.modules.companies.infrastructure.persistence.entity.CompanyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JpaCompanyRepository extends JpaRepository<CompanyEntity,Long> {


    Optional<CompanyEntity> findByEmail(String email);

    Optional<CompanyEntity> findByCode(String code);

    List<CompanyEntity> findByStatus(Long status);

    boolean existsByEmail(String email);

    boolean existsByCode(String code);

    boolean existsByTaxId(String code);
}
