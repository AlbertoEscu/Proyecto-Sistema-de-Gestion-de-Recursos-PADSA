package com.padsa.recursos.service;

import com.padsa.recursos.dto.EmpleadoCatalogoDTO;
import com.padsa.recursos.dto.EmpleadoRequestDTO;
import com.padsa.recursos.dto.EmpleadoResponseDTO;

import java.util.List;

public interface EmpleadoService {

    EmpleadoResponseDTO create(EmpleadoRequestDTO request);

    EmpleadoResponseDTO update(Long id, EmpleadoRequestDTO request);

    EmpleadoResponseDTO findById(Long id);

    List<EmpleadoResponseDTO> findAll();

    List<EmpleadoCatalogoDTO> findCatalogo();

    void delete(Long id);
}
