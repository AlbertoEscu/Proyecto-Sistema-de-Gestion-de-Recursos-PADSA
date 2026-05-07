package com.padsa.recursos.service;

import com.padsa.recursos.dto.ReporteMensualRequestDTO;
import com.padsa.recursos.dto.ReporteMensualResponseDTO;

import java.time.LocalDate;
import java.util.List;

public interface ReporteMensualService {

    ReporteMensualResponseDTO create(ReporteMensualRequestDTO request);

    ReporteMensualResponseDTO update(Long id, ReporteMensualRequestDTO request);

    ReporteMensualResponseDTO findById(Long id);

    List<ReporteMensualResponseDTO> findAll();

    void delete(Long id);

    List<ReporteMensualResponseDTO> findAll(Long proyectoId, LocalDate fechaInicio, LocalDate fechaFin);
}
