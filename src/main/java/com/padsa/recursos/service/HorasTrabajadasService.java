package com.padsa.recursos.service;

import com.padsa.recursos.dto.HorasTrabajadasRequestDTO;
import com.padsa.recursos.dto.HorasTrabajadasResponseDTO;

import java.util.List;

public interface HorasTrabajadasService {

    HorasTrabajadasResponseDTO create(HorasTrabajadasRequestDTO request);

    HorasTrabajadasResponseDTO update(Long id, HorasTrabajadasRequestDTO request);

    HorasTrabajadasResponseDTO findById(Long id);

    List<HorasTrabajadasResponseDTO> findAll();

    void delete(Long id);
}
