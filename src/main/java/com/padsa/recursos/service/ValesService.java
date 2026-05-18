package com.padsa.recursos.service;

import com.padsa.recursos.dto.ValesRequestDTO;
import com.padsa.recursos.dto.ValesResponseDTO;

import java.util.List;

public interface ValesService {

    ValesResponseDTO create(ValesRequestDTO request);

    ValesResponseDTO update(Long id, ValesRequestDTO request);

    ValesResponseDTO findById(Long id);

    List<ValesResponseDTO> findAll();

    List<ValesResponseDTO> findByEmpleadoId(Long empleadoId);

    void delete(Long id);
}
