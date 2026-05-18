package com.padsa.recursos.service.impl;

import com.padsa.recursos.dto.ValesRequestDTO;
import com.padsa.recursos.dto.ValesResponseDTO;
import com.padsa.recursos.exception.BadRequestException;
import com.padsa.recursos.exception.ResourceNotFoundException;
import com.padsa.recursos.mapper.ValesMapper;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import com.padsa.recursos.model.entity.ValesEntity;
import com.padsa.recursos.repository.EmpleadoRepository;
import com.padsa.recursos.repository.ValesRepository;
import com.padsa.recursos.service.ValesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ValesServiceImpl implements ValesService {

    private final ValesRepository repository;
    private final EmpleadoRepository empleadoRepository;
    private final ValesMapper mapper;

    @Override
    public ValesResponseDTO create(ValesRequestDTO request) {
        // Validar que la clave sea única
        if (repository.existsByClave(request.getClave())) {
            throw new BadRequestException("La clave del vale ya existe: " + request.getClave());
        }

        // Convertir DTO a entidad
        ValesEntity entity = mapper.toEntity(request);

        // Cargar y validar empleado
        EmpleadoEntity empleado = empleadoRepository.findById(request.getEmpleadoId())
            .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado con ID: " + request.getEmpleadoId()));

        entity.setEmpleado(empleado);

        // Establecer estatus por defecto si no se proporciona
        if (entity.getEstatus() == null) {
            entity.setEstatus("A");
        }

        entity = repository.save(entity);
        return mapper.toResponseDTO(entity);
    }

    @Override
    public ValesResponseDTO update(Long id, ValesRequestDTO request) {
        ValesEntity entity = repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Vale no encontrado con ID: " + id));

        // Validar que la clave sea única si cambió
        if (!entity.getClave().equals(request.getClave()) && repository.existsByClave(request.getClave())) {
            throw new BadRequestException("La clave del vale ya existe: " + request.getClave());
        }

        // Actualizar campos de la DTO
        mapper.updateEntityFromDTO(request, entity);

        // Si cambió el empleado, validar que exista
        if (!entity.getEmpleado().getId().equals(request.getEmpleadoId())) {
            EmpleadoEntity empleado = empleadoRepository.findById(request.getEmpleadoId())
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado con ID: " + request.getEmpleadoId()));
            entity.setEmpleado(empleado);
        }

        entity = repository.save(entity);
        return mapper.toResponseDTO(entity);
    }

    @Override
    public ValesResponseDTO findById(Long id) {
        ValesEntity entity = repository.findByIdWithRelations(id)
            .orElseThrow(() -> new ResourceNotFoundException("Vale no encontrado con ID: " + id));
        return mapper.toResponseDTO(entity);
    }

    @Override
    public List<ValesResponseDTO> findAll() {
        return repository.findAllWithRelations().stream()
            .filter(e -> "A".equals(e.getEstatus()))
            .map(mapper::toResponseDTO)
            .toList();
    }

    @Override
    public List<ValesResponseDTO> findByEmpleadoId(Long empleadoId) {
        // Validar que el empleado exista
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
        ValesEntity entity = repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Vale no encontrado con ID: " + id));
        entity.setEstatus("I");
        repository.save(entity);
    }
}
