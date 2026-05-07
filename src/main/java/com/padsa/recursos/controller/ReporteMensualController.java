package com.padsa.recursos.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.padsa.recursos.dto.ReporteMensualResponseDTO;
import com.padsa.recursos.service.ReporteMensualService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/reportes-mensuales")
@RequiredArgsConstructor
public class ReporteMensualController {

    private final ReporteMensualService reporteService;

    @GetMapping
    public ResponseEntity<List<ReporteMensualResponseDTO>> findAll(
            @RequestParam(required = false) Long proyectoId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin) {

        List<ReporteMensualResponseDTO> response = reporteService.findAll(proyectoId, fechaInicio, fechaFin);

        return ResponseEntity.ok(response);
    }
}
