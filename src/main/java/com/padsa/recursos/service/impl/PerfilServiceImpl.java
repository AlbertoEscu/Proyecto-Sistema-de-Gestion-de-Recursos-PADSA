package com.padsa.recursos.service.impl;

import com.padsa.recursos.dto.PerfilRequestDTO;
import com.padsa.recursos.dto.PerfilResponseDTO;
import com.padsa.recursos.exception.BadRequestException;
import com.padsa.recursos.exception.ResourceNotFoundException;
import com.padsa.recursos.mapper.PerfilMapper;
import com.padsa.recursos.model.entity.PerfilEntity;
import com.padsa.recursos.repository.PerfilRepository;
import com.padsa.recursos.service.PerfilService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PerfilServiceImpl implements PerfilService {

    private final PerfilRepository repository;

    private final PerfilMapper mapper;

    @Override
    public PerfilResponseDTO create(PerfilRequestDTO request) {

        if (repository.existsByClave(request.getClave())) {

            throw new BadRequestException("Clave ya existe");

        }

        PerfilEntity entity = mapper.toEntity(request);

        if (entity.getEstatus() == null) {
            entity.setEstatus("A");
        }

        entity = repository.save(entity);

        return mapper.toResponseDTO(entity);

    }

    @Override
    public PerfilResponseDTO update(Long id, PerfilRequestDTO request) {

        PerfilEntity entity = repository.findById(id)

            .orElseThrow(() -> new ResourceNotFoundException("Perfil no encontrado"));

        if (!entity.getClave().equals(request.getClave()) && repository.existsByClave(request.getClave())) {

            throw new BadRequestException("Clave ya existe");

        }

        mapper.updateEntityFromDTO(request, entity);

        entity = repository.save(entity);

        return mapper.toResponseDTO(entity);

    }

    @Override
    public PerfilResponseDTO findById(Long id) {

        PerfilEntity entity = repository.findById(id)

            .orElseThrow(() -> new ResourceNotFoundException("Perfil no encontrado"));

        return mapper.toResponseDTO(entity);

    }

    @Override
    public List<PerfilResponseDTO> findAll() {

        return repository.findAll().stream()

            .filter(e -> "A".equals(e.getEstatus()))

            .map(mapper::toResponseDTO)

            .collect(Collectors.toList());

    }

    @Override
    public void delete(Long id) {

        PerfilEntity entity = repository.findById(id)

            .orElseThrow(() -> new ResourceNotFoundException("Perfil no encontrado"));

        entity.setEstatus("I");

        repository.save(entity);

    }

}


