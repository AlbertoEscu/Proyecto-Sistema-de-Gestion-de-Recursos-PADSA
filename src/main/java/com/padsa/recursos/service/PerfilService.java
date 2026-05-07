package com.padsa.recursos.service;

import com.padsa.recursos.dto.PerfilRequestDTO;
import com.padsa.recursos.dto.PerfilResponseDTO;

import java.util.List;

public interface PerfilService {

    PerfilResponseDTO create(PerfilRequestDTO request);

    PerfilResponseDTO update(Long id, PerfilRequestDTO request);

    PerfilResponseDTO findById(Long id);

    List<PerfilResponseDTO> findAll();

    void delete(Long id);
}
