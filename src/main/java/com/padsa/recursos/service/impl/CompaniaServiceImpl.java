package com.padsa.recursos.service.impl;

import com.padsa.recursos.dto.CompaniaRequestDTO;
import com.padsa.recursos.dto.CompaniaResponseDTO;
import com.padsa.recursos.exception.BadRequestException;
import com.padsa.recursos.exception.ResourceNotFoundException;
import com.padsa.recursos.mapper.CompaniaMapper;
import com.padsa.recursos.model.entity.CompaniaEntity;
import com.padsa.recursos.repository.CompaniaRepository;
import com.padsa.recursos.service.CompaniaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CompaniaServiceImpl implements CompaniaService {

    private final CompaniaRepository repository;

    private final CompaniaMapper mapper;

    @Override
    public CompaniaResponseDTO create(CompaniaRequestDTO request) {

        if (repository.existsByClave(request.getClave())) {

            throw new BadRequestException("Clave ya existe");

        }

        CompaniaEntity entity = mapper.toEntity(request);

        if (entity.getEstatus() == null) {
            entity.setEstatus("A");
        }

        entity = repository.save(entity);

        return mapper.toResponseDTO(entity);

    }

    @Override
    public CompaniaResponseDTO update(Long id, CompaniaRequestDTO request) {

        CompaniaEntity entity = repository.findById(id)

            .orElseThrow(() -> new ResourceNotFoundException("Compania no encontrada"));

        if (!entity.getClave().equals(request.getClave()) && repository.existsByClave(request.getClave())) {

            throw new BadRequestException("Clave ya existe");

        }

        mapper.updateEntityFromDTO(request, entity);

        entity = repository.save(entity);

        return mapper.toResponseDTO(entity);

    }

    @Override
    public CompaniaResponseDTO findById(Long id) {

        CompaniaEntity entity = repository.findById(id)

            .orElseThrow(() -> new ResourceNotFoundException("Compania no encontrada"));

        return mapper.toResponseDTO(entity);

    }

    @Override
    public List<CompaniaResponseDTO> findAll() {

        return repository.findAll().stream()

            .filter(e -> "A".equals(e.getEstatus()))

            .map(mapper::toResponseDTO)

            .collect(Collectors.toList());

    }

    @Override
    public void delete(Long id) {

        CompaniaEntity entity = repository.findById(id)

            .orElseThrow(() -> new ResourceNotFoundException("Compania no encontrada"));

        entity.setEstatus("I");

        repository.save(entity);

    }

}


