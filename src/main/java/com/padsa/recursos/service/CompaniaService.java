package com.padsa.recursos.service;

import com.padsa.recursos.dto.CompaniaRequestDTO;
import com.padsa.recursos.dto.CompaniaResponseDTO;

import java.util.List;

public interface CompaniaService {

    CompaniaResponseDTO create(CompaniaRequestDTO request);

    CompaniaResponseDTO update(Long id, CompaniaRequestDTO request);

    CompaniaResponseDTO findById(Long id);

    List<CompaniaResponseDTO> findAll();

    void delete(Long id);
}
