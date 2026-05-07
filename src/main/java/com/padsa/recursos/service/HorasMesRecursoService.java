package com.padsa.recursos.service;

import com.padsa.recursos.dto.HorasMesRecursoRequestDTO;
import com.padsa.recursos.dto.HorasMesRecursoResponseDTO;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

public interface HorasMesRecursoService {
    HorasMesRecursoResponseDTO create(HorasMesRecursoRequestDTO request);
    HorasMesRecursoResponseDTO update(Long id, HorasMesRecursoRequestDTO request);
    HorasMesRecursoResponseDTO findById(Long id);
    List<HorasMesRecursoResponseDTO> findAll();
    void delete(Long id);
    List<HorasMesRecursoResponseDTO> findWithFilters(Long empleadoId, Long proyectoId, LocalDate fechaInicio, LocalDate fechaFin);
    String uploadFile(MultipartFile file);
    String uploadMultiple(List<MultipartFile> files);
}
