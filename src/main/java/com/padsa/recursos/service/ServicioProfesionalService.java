package com.padsa.recursos.service;

import com.padsa.recursos.dto.ServicioProfesionalRequestDTO;
import com.padsa.recursos.dto.ServicioProfesionalResponseDTO;

import java.util.List;

public interface ServicioProfesionalService {

    ServicioProfesionalResponseDTO create(ServicioProfesionalRequestDTO request);

    ServicioProfesionalResponseDTO update(Long id, ServicioProfesionalRequestDTO request);

    ServicioProfesionalResponseDTO findById(Long id);

    List<ServicioProfesionalResponseDTO> findAll();

    void delete(Long id);
}
