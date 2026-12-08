package com.colegio.gestionescolar.modules.menu.infrastructure.controller;

import com.colegio.gestionescolar.modules.menu.application.dto.response.MenuResponse;
import com.colegio.gestionescolar.modules.menu.domain.model.Menu;
import com.colegio.gestionescolar.modules.menu.domain.port.usecase.MenuUseCase;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/menu")

public class MenuController {

    private final MenuUseCase menuUseCase;


    @GetMapping
    public ResponseEntity<List<MenuResponse>> getAllWithChildren(
            @RequestParam List<String> roles) {

        try {
            return ResponseEntity.ok(menuUseCase.findAllWithChildren(roles));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }
}