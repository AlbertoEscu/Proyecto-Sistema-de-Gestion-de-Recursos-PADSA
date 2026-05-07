package com.padsa.recursos.service.impl;

import com.padsa.recursos.dto.EmpleadoProyectoRequestDTO;
import com.padsa.recursos.dto.EmpleadoProyectoResponseDTO;
import com.padsa.recursos.exception.BadRequestException;
import com.padsa.recursos.exception.ResourceNotFoundException;
import com.padsa.recursos.mapper.EmpleadoProyectoMapper;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import com.padsa.recursos.model.entity.EmpleadoProyectoEntity;
import com.padsa.recursos.model.entity.ProyectoEntity;
import com.padsa.recursos.repository.EmpleadoProyectoRepository;
import com.padsa.recursos.repository.EmpleadoRepository;
import com.padsa.recursos.repository.ProyectoRepository;
import com.padsa.recursos.service.EmpleadoProyectoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmpleadoProyectoServiceImpl implements EmpleadoProyectoService {

    private final EmpleadoProyectoRepository repository;
    private final EmpleadoRepository empleadoRepository;
    private final ProyectoRepository proyectoRepository;
    private final EmpleadoProyectoMapper mapper;

    @Override
    public EmpleadoProyectoResponseDTO create(EmpleadoProyectoRequestDTO request) {

        // =========================
        // VALIDAR CLAVE (ya lo tienes)
        // =========================
        if (repository.existsByClave(request.getClave())) {
            throw new BadRequestException("Clave ya existe");
        }

        // =========================
        // VALIDAR DUPLICADO REAL (CLAVE DEL PROBLEMA)
        // =========================
        if (repository.existsByEmpleadoIdAndProyectoId(
                request.getEmpleadoId(),
                request.getProyectoId())) {
            throw new BadRequestException(
                    "El empleado ya está asignado a este proyecto");
        }

        // =========================
        // MAPEO
        // =========================
        EmpleadoProyectoEntity entity = mapper.toEntity(request);

        if (entity.getEstatus() == null) {
            entity.setEstatus("A");
        }

        // =========================
        // VALIDAR EMPLEADO
        // =========================
        EmpleadoEntity empleado = empleadoRepository.findById(request.getEmpleadoId())
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado"));

        entity.setEmpleado(empleado);

        // =========================
        // VALIDAR PROYECTO
        // =========================
        ProyectoEntity proyecto = proyectoRepository.findById(request.getProyectoId())
                .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado"));

        entity.setProyecto(proyecto);

        // =========================
        // GUARDAR
        // =========================
        entity = repository.save(entity);

        return mapper.toResponseDTO(entity);
    }

    @Override
    public EmpleadoProyectoResponseDTO update(Long id, EmpleadoProyectoRequestDTO request) {

        EmpleadoProyectoEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("EmpleadoProyecto no encontrado"));

        if (!entity.getClave().equals(request.getClave()) && repository.existsByClave(request.getClave())) {
            throw new BadRequestException("Clave ya existe");
        }

        mapper.updateEntityFromDTO(request, entity);

        EmpleadoEntity empleado = empleadoRepository.findById(request.getEmpleadoId())
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado"));
        entity.setEmpleado(empleado);

        ProyectoEntity proyecto = proyectoRepository.findById(request.getProyectoId())
                .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado"));
        entity.setProyecto(proyecto);

        entity = repository.save(entity);
        return mapper.toResponseDTO(entity);
    }

    @Override
    public EmpleadoProyectoResponseDTO findById(Long id) {

        EmpleadoProyectoEntity entity = repository.findByIdWithRelations(id)
                .orElseThrow(() -> new ResourceNotFoundException("EmpleadoProyecto no encontrado"));

        return mapper.toResponseDTO(entity);
    }

    @Override
    public List<EmpleadoProyectoResponseDTO> findAll() {

        return repository.findAllActivosWithRelations()
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    @Override
    public void delete(Long id) {

        EmpleadoProyectoEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("EmpleadoProyecto no encontrado"));

        entity.setEstatus("I");
        repository.save(entity);
    }

}


