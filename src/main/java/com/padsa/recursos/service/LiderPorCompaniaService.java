package com.padsa.recursos.service;

import com.padsa.recursos.dto.LiderPorCompaniaRequestDTO;
import com.padsa.recursos.dto.LiderPorCompaniaResponseDTO;

import java.util.List;

public interface LiderPorCompaniaService {

    LiderPorCompaniaResponseDTO create(LiderPorCompaniaRequestDTO request);

    LiderPorCompaniaResponseDTO update(Long id, LiderPorCompaniaRequestDTO request);

    LiderPorCompaniaResponseDTO findById(Long id);

    List<LiderPorCompaniaResponseDTO> findAll();

    void delete(Long id);
}
