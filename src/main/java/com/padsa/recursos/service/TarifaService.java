package com.padsa.recursos.service;

import com.padsa.recursos.dto.TarifaRequestDTO;
import com.padsa.recursos.dto.TarifaResponseDTO;

import java.util.List;

public interface TarifaService {

    TarifaResponseDTO create(TarifaRequestDTO request);

    TarifaResponseDTO update(Long id, TarifaRequestDTO request);

    TarifaResponseDTO findById(Long id);

    List<TarifaResponseDTO> findAll();

    void delete(Long id);
}
