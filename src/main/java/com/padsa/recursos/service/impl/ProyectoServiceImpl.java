package com.padsa.recursos.service.impl;

import com.padsa.recursos.dto.ProyectoRequestDTO;
import com.padsa.recursos.dto.ProyectoResponseDTO;
import com.padsa.recursos.exception.BadRequestException;
import com.padsa.recursos.exception.ResourceNotFoundException;
import com.padsa.recursos.mapper.ProyectoMapper;
import com.padsa.recursos.model.entity.ClienteEntity;
import com.padsa.recursos.model.entity.ProyectoEntity;
import com.padsa.recursos.repository.ClienteRepository;
import com.padsa.recursos.repository.ProyectoRepository;
import com.padsa.recursos.service.ProyectoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProyectoServiceImpl implements ProyectoService {

    private final ProyectoRepository repository;
    private final ClienteRepository clienteRepository;
    private final ProyectoMapper mapper;

    @Override
    public ProyectoResponseDTO create(ProyectoRequestDTO request) {

        if (repository.existsByClave(request.getClave())) {
            throw new BadRequestException("Clave ya existe");
        }

        ProyectoEntity entity = mapper.toEntity(request);

        if (entity.getEstatus() == null) {
            entity.setEstatus("A");
        }

        if (request.getClienteId() != null) {
            ClienteEntity cliente = clienteRepository.findById(request.getClienteId())
                    .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));
            entity.setCliente(cliente);
        } else {
            throw new BadRequestException("Cliente es requerido");
        }

        entity = repository.save(entity);
        repository.flush();
        return mapper.toResponseDTO(entity);
    }

    @Override
    public ProyectoResponseDTO update(Long id, ProyectoRequestDTO request) {

        ProyectoEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado"));

        if (!entity.getClave().equals(request.getClave())
                && repository.existsByClave(request.getClave())) {
            throw new BadRequestException("Clave ya existe");
        }

        mapper.updateEntityFromDTO(request, entity);

        if (request.getClienteId() != null) {
            ClienteEntity cliente = clienteRepository.findById(request.getClienteId())
                    .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));
            entity.setCliente(cliente);
        } else {
            entity.setCliente(null);
        }

        repository.save(entity);

        ProyectoEntity reloaded = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado"));

        return mapper.toResponseDTO(reloaded);
    }

    @Override
    public ProyectoResponseDTO findById(Long id) {

        ProyectoEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado"));

        return mapper.toResponseDTO(entity);
    }

    @Override
    public List<ProyectoResponseDTO> findAll() {

        return repository.findAllActivosWithCliente()
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    @Override
    public void delete(Long id) {

        ProyectoEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado"));

        entity.setEstatus("I");
        repository.save(entity);
    }

}


