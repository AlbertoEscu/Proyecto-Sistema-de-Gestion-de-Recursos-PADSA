package com.padsa.recursos.service;

import com.padsa.recursos.dto.ClienteRequestDTO;
import com.padsa.recursos.dto.ClienteResponseDTO;

import java.util.List;

public interface ClienteService {

    ClienteResponseDTO create(ClienteRequestDTO request);

    ClienteResponseDTO update(Long id, ClienteRequestDTO request);

    ClienteResponseDTO findById(Long id);

    List<ClienteResponseDTO> findAll();

    void delete(Long id);
}
