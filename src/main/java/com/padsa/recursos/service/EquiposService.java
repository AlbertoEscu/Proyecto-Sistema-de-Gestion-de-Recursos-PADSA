package com.padsa.recursos.service;

import com.padsa.recursos.dto.EquiposRequestDTO;
import com.padsa.recursos.dto.EquiposResponseDTO;

import java.util.List;

public interface EquiposService {

    EquiposResponseDTO create(EquiposRequestDTO request);

    EquiposResponseDTO update(Long id, EquiposRequestDTO request);

    EquiposResponseDTO findById(Long id);

    List<EquiposResponseDTO> findAll();

    List<EquiposResponseDTO> findByEmpleadoId(Long empleadoId);

    void delete(Long id);
}
