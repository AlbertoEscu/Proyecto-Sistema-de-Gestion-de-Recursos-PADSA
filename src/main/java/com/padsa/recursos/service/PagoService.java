package com.padsa.recursos.service;

import com.padsa.recursos.dto.PagoRequestDTO;
import com.padsa.recursos.dto.PagoResponseDTO;

import java.util.List;

public interface PagoService {

    PagoResponseDTO create(PagoRequestDTO request);

    PagoResponseDTO update(Long id, PagoRequestDTO request);

    PagoResponseDTO findById(Long id);

    List<PagoResponseDTO> findAll();

    void delete(Long id);
}
