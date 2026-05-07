package com.padsa.recursos.service.impl;

import com.padsa.recursos.dto.ClienteRequestDTO;
import com.padsa.recursos.dto.ClienteResponseDTO;
import com.padsa.recursos.exception.BadRequestException;
import com.padsa.recursos.exception.ResourceNotFoundException;
import com.padsa.recursos.mapper.ClienteMapper;
import com.padsa.recursos.model.entity.ClienteEntity;
import com.padsa.recursos.repository.ClienteRepository;
import com.padsa.recursos.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository repository;

    private final ClienteMapper mapper;

    @Override
    public ClienteResponseDTO create(ClienteRequestDTO request) {

        if (repository.existsByClave(request.getClave())) {

            throw new BadRequestException("Clave ya existe");

        }

        ClienteEntity entity = mapper.toEntity(request);

        if (entity.getEstatus() == null) {
            entity.setEstatus("A");
        }

        entity = repository.save(entity);

        return mapper.toResponseDTO(entity);

    }

    @Override
    public ClienteResponseDTO update(Long id, ClienteRequestDTO request) {

        ClienteEntity entity = repository.findById(id)

            .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));

        if (!entity.getClave().equals(request.getClave()) && repository.existsByClave(request.getClave())) {

            throw new BadRequestException("Clave ya existe");

        }

        mapper.updateEntityFromDTO(request, entity);

        entity = repository.save(entity);

        return mapper.toResponseDTO(entity);

    }

    @Override
    public ClienteResponseDTO findById(Long id) {

        ClienteEntity entity = repository.findById(id)

            .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));

        return mapper.toResponseDTO(entity);

    }

    @Override
    public List<ClienteResponseDTO> findAll() {

        return repository.findAll().stream()

            .filter(e -> "A".equals(e.getEstatus()))

            .map(mapper::toResponseDTO)

            .collect(Collectors.toList());

    }

    @Override
    public void delete(Long id) {

        ClienteEntity entity = repository.findById(id)

            .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));

        entity.setEstatus("I");

        repository.save(entity);

    }

}


