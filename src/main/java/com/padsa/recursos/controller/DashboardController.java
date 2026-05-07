package com.padsa.recursos.controller;

import com.padsa.recursos.dto.DashboardKpisResponseDTO;
import com.padsa.recursos.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService service;

    @GetMapping("/kpis")
    public ResponseEntity<DashboardKpisResponseDTO> getKpis() {
        DashboardKpisResponseDTO response = service.getKpis();
        return ResponseEntity.ok(response);
    }
}

