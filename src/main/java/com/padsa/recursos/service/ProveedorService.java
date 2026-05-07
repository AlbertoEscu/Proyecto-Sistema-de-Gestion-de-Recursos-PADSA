package com.padsa.recursos.service;

import com.padsa.recursos.dto.ProveedorRequestDTO;
import com.padsa.recursos.dto.ProveedorResponseDTO;

import java.util.List;

public interface ProveedorService {

    ProveedorResponseDTO create(ProveedorRequestDTO request);

    ProveedorResponseDTO update(Long id, ProveedorRequestDTO request);

    ProveedorResponseDTO findById(Long id);

    List<ProveedorResponseDTO> findAll();

    void delete(Long id);
}
