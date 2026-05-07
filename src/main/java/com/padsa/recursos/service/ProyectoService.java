package com.padsa.recursos.service;

import com.padsa.recursos.dto.ProyectoRequestDTO;
import com.padsa.recursos.dto.ProyectoResponseDTO;

import java.util.List;

public interface ProyectoService {

    ProyectoResponseDTO create(ProyectoRequestDTO request);

    ProyectoResponseDTO update(Long id, ProyectoRequestDTO request);

    ProyectoResponseDTO findById(Long id);

    List<ProyectoResponseDTO> findAll();

    void delete(Long id);
}
