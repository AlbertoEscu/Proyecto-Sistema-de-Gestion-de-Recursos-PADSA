package com.padsa.recursos.service;

import com.padsa.recursos.dto.EmpleadoProyectoRequestDTO;
import com.padsa.recursos.dto.EmpleadoProyectoResponseDTO;

import java.util.List;

public interface EmpleadoProyectoService {

    EmpleadoProyectoResponseDTO create(EmpleadoProyectoRequestDTO request);

    EmpleadoProyectoResponseDTO update(Long id, EmpleadoProyectoRequestDTO request);

    EmpleadoProyectoResponseDTO findById(Long id);

    List<EmpleadoProyectoResponseDTO> findAll();

    void delete(Long id);
}
