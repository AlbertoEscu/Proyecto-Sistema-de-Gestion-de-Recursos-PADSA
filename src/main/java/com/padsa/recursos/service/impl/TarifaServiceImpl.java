package com.padsa.recursos.service.impl;

import com.padsa.recursos.dto.TarifaRequestDTO;
import com.padsa.recursos.dto.TarifaResponseDTO;
import com.padsa.recursos.exception.BadRequestException;
import com.padsa.recursos.exception.ResourceNotFoundException;
import com.padsa.recursos.mapper.TarifaMapper;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import com.padsa.recursos.model.entity.ProyectoEntity;
import com.padsa.recursos.model.entity.TarifaEntity;
import com.padsa.recursos.repository.EmpleadoRepository;
import com.padsa.recursos.repository.ProyectoRepository;
import com.padsa.recursos.repository.TarifaRepository;
import com.padsa.recursos.service.TarifaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TarifaServiceImpl implements TarifaService {

    private final TarifaRepository repository;
    private final ProyectoRepository proyectoRepository;
    private final EmpleadoRepository empleadoRepository;
    private final TarifaMapper mapper;

    @Override
    public TarifaResponseDTO create(TarifaRequestDTO request) {

        if (repository.existsByClave(request.getClave())) {
            throw new BadRequestException("Clave ya existe");
        }

        TarifaEntity entity = mapper.toEntity(request);

        if (entity.getEstatus() == null) {
            entity.setEstatus("A");
        }

        if (request.getProyectoId() != null) {
            ProyectoEntity proyecto = proyectoRepository.findById(request.getProyectoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado"));
            entity.setProyecto(proyecto);
        }

        if (request.getEmpleadoId() != null) {
            EmpleadoEntity empleado = empleadoRepository.findById(request.getEmpleadoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado"));
            entity.setEmpleado(empleado);
        }

        entity = repository.save(entity);
        entity = repository.findByIdWithRelations(entity.getId()).get();
        return mapper.toResponseDTO(entity);
    }

    @Override
    public TarifaResponseDTO update(Long id, TarifaRequestDTO request) {

        TarifaEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarifa no encontrada"));

        if (!entity.getClave().equals(request.getClave()) && repository.existsByClave(request.getClave())) {
            throw new BadRequestException("Clave ya existe");
        }

        mapper.updateEntityFromDTO(request, entity);

        if (request.getProyectoId() != null) {
            ProyectoEntity proyecto = proyectoRepository.findById(request.getProyectoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado"));
            entity.setProyecto(proyecto);
        }

        if (request.getEmpleadoId() != null) {
            EmpleadoEntity empleado = empleadoRepository.findById(request.getEmpleadoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado"));
            entity.setEmpleado(empleado);
        }

        entity = repository.save(entity);
        entity = repository.findByIdWithRelations(entity.getId()).get();
        return mapper.toResponseDTO(entity);
    }

    @Override
    public TarifaResponseDTO findById(Long id) {

        TarifaEntity entity = repository.findByIdWithRelations(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarifa no encontrada"));

        return mapper.toResponseDTO(entity);
    }

    @Override
    public List<TarifaResponseDTO> findAll() {

        return repository.findAllActiveWithRelations()
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    @Override
    public void delete(Long id) {

        TarifaEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarifa no encontrada"));

        entity.setEstatus("I");
        repository.save(entity);
    }
}


