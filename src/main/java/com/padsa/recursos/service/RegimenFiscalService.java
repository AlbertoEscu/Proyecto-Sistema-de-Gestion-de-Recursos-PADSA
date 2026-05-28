package com.padsa.recursos.service;

import com.padsa.recursos.dto.RegimenFiscalRequestDTO;
import com.padsa.recursos.dto.RegimenFiscalResponseDTO;

import java.util.List;

public interface RegimenFiscalService {

    RegimenFiscalResponseDTO create(RegimenFiscalRequestDTO request);

    RegimenFiscalResponseDTO update(Long id, RegimenFiscalRequestDTO request);

    RegimenFiscalResponseDTO findById(Long id);

    List<RegimenFiscalResponseDTO> findAll();

    void delete(Long id);
}
