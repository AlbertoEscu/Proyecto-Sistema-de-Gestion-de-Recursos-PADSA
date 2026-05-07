package com.padsa.recursos.service;

import com.padsa.recursos.dto.VacacionRequestDTO;
import com.padsa.recursos.dto.VacacionResponseDTO;

import java.util.List;

public interface VacacionService {

    VacacionResponseDTO create(VacacionRequestDTO request);

    VacacionResponseDTO update(Long id, VacacionRequestDTO request);

    VacacionResponseDTO findById(Long id);

    List<VacacionResponseDTO> findAll();

    void delete(Long id);
}
