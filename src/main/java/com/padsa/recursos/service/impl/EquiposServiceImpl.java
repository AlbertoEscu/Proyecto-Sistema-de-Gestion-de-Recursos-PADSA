package com.padsa.recursos.service.impl;

import com.padsa.recursos.dto.EquiposRequestDTO;
import com.padsa.recursos.dto.EquiposResponseDTO;
import com.padsa.recursos.exception.BadRequestException;
import com.padsa.recursos.exception.ResourceNotFoundException;
import com.padsa.recursos.mapper.EquiposMapper;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import com.padsa.recursos.model.entity.EquiposEntity;
import com.padsa.recursos.repository.EmpleadoRepository;
import com.padsa.recursos.repository.EquiposRepository;
import com.padsa.recursos.service.EquiposService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquiposServiceImpl implements EquiposService {

    private final EquiposRepository repository;
    private final EmpleadoRepository empleadoRepository;
    private final EquiposMapper mapper;

    @Override
    public EquiposResponseDTO create(EquiposRequestDTO request) {

        if (repository.existsByClave(request.getClave())) {
            throw new BadRequestException("Clave ya existe");
        }

        EquiposEntity entity = mapper.toEntity(request);

        EmpleadoEntity empleado = empleadoRepository.findById(request.getEmpleadoId())
            .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado con ID: " + request.getEmpleadoId()));
        entity.setEmpleado(empleado);

        if (entity.getEstatus() == null) {
            entity.setEstatus("A");
        }

        entity = repository.save(entity);
        return mapper.toResponseDTO(entity);
    }

    @Override
    public EquiposResponseDTO update(Long id, EquiposRequestDTO request) {

        EquiposEntity entity = repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Equipo no encontrado"));

        if (!entity.getClave().equals(request.getClave()) && repository.existsByClave(request.getClave())) {
            throw new BadRequestException("Clave ya existe");
        }

        mapper.updateEntityFromDTO(request, entity);

        if (!entity.getEmpleado().getId().equals(request.getEmpleadoId())) {
            EmpleadoEntity empleado = empleadoRepository.findById(request.getEmpleadoId())
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado con ID: " + request.getEmpleadoId()));
            entity.setEmpleado(empleado);
        }

        entity = repository.save(entity);
        return mapper.toResponseDTO(entity);
    }

    @Override
    public EquiposResponseDTO findById(Long id) {

        EquiposEntity entity = repository.findByIdWithRelations(id)
            .orElseThrow(() -> new ResourceNotFoundException("Equipo no encontrado"));

        return mapper.toResponseDTO(entity);
    }

    @Override
    public List<EquiposResponseDTO> findAll() {

        return repository.findAllWithRelations().stream()
            .filter(e -> "A".equals(e.getEstatus()))
            .map(mapper::toResponseDTO)
            .toList();
    }

    @Override
    public List<EquiposResponseDTO> findByEmpleadoId(Long empleadoId) {
        if (!empleadoRepository.existsById(empleadoId)) {
            throw new ResourceNotFoundException("Empleado no encontrado con ID: " + empleadoId);
        }

        return repository.findByEmpleadoId(empleadoId).stream()
            .filter(e -> "A".equals(e.getEstatus()))
            .map(mapper::toResponseDTO)
            .toList();
    }

    @Override
    public void delete(Long id) {

        EquiposEntity entity = repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Equipo no encontrado"));

        entity.setEstatus("I");
        repository.save(entity);
    }
}
