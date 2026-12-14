package com.colegio.gestionescolar.modules.companies.infrastructure.controller;

import com.colegio.gestionescolar.modules.companies.application.dto.request.CompanyRequest;
import com.colegio.gestionescolar.modules.companies.application.dto.response.CompanyResponse;
import com.colegio.gestionescolar.modules.companies.domain.port.usecase.CompanyUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RequiredArgsConstructor
@RestController
@RequestMapping("/companies")

public class CompanyController {

    private final CompanyUseCase companyUseCase;

    @PreAuthorize("hasAuthority('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<CompanyResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(companyUseCase.findById(id));
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<CompanyResponse> findByCode(@PathVariable String code) {
        return ResponseEntity.ok(companyUseCase.findByCode(code));
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<CompanyResponse> create(
            @RequestPart(value = "file", required = false) MultipartFile file,
            @Valid @RequestPart("company") CompanyRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(companyUseCase.save(file, request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompanyResponse> update(
            @PathVariable Long id,
            @RequestPart("file") MultipartFile file,
            @Valid @RequestPart("company") CompanyRequest request
    ) {
        return ResponseEntity.ok(companyUseCase.update(id, file, request));
    }
}
