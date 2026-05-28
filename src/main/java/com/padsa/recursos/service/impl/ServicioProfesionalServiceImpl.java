package com.padsa.recursos.service.impl;

import com.padsa.recursos.dto.ServicioProfesionalRequestDTO;
import com.padsa.recursos.dto.ServicioProfesionalResponseDTO;
import com.padsa.recursos.exception.BadRequestException;
import com.padsa.recursos.exception.ResourceNotFoundException;
import com.padsa.recursos.mapper.ServicioProfesionalMapper;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import com.padsa.recursos.model.entity.RegimenFiscalEntity;
import com.padsa.recursos.model.entity.ServicioProfesionalEntity;
import com.padsa.recursos.repository.EmpleadoRepository;
import com.padsa.recursos.repository.RegimenFiscalRepository;
import com.padsa.recursos.repository.ServicioProfesionalRepository;
import com.padsa.recursos.service.ServicioProfesionalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServicioProfesionalServiceImpl implements ServicioProfesionalService {

    private final ServicioProfesionalRepository repository;
    private final EmpleadoRepository empleadoRepository;
    private final RegimenFiscalRepository regimenFiscalRepository;
    private final ServicioProfesionalMapper mapper;

    @Override
    public ServicioProfesionalResponseDTO create(ServicioProfesionalRequestDTO request) {
        if (repository.existsByClave(request.getClave())) {
            throw new BadRequestException("Clave ya existe");
        }

        ServicioProfesionalEntity entity = mapper.toEntity(request);

        EmpleadoEntity empleado = empleadoRepository.findById(request.getEmpleadoId())
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado"));
        entity.setEmpleado(empleado);

        RegimenFiscalEntity regimenFiscal = null;
        if (request.getRegimenFiscalId() != null) {
            regimenFiscal = regimenFiscalRepository.findById(request.getRegimenFiscalId()).orElse(null);
        }
        entity.setRegimenFiscal(regimenFiscal);

        if (entity.getEstatus() == null) {
            entity.setEstatus("A");
        }

        entity = repository.save(entity);
        entity = repository.findByIdWithRelations(entity.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Servicio profesional no encontrado tras crear"));

        return mapper.toResponseDTO(entity);
    }

    @Override
    public ServicioProfesionalResponseDTO update(Long id, ServicioProfesionalRequestDTO request) {
        ServicioProfesionalEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Servicio profesional no encontrado"));

        if (!entity.getClave().equals(request.getClave()) && repository.existsByClave(request.getClave())) {
            throw new BadRequestException("Clave ya existe");
        }

        mapper.updateEntityFromDTO(request, entity);

        EmpleadoEntity empleado = empleadoRepository.findById(request.getEmpleadoId())
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado"));
        entity.setEmpleado(empleado);

        RegimenFiscalEntity regimenFiscal = null;
        if (request.getRegimenFiscalId() != null) {
            regimenFiscal = regimenFiscalRepository.findById(request.getRegimenFiscalId()).orElse(null);
        }
        entity.setRegimenFiscal(regimenFiscal);

        entity = repository.save(entity);
        entity = repository.findByIdWithRelations(entity.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Servicio profesional no encontrado tras actualizar"));

        return mapper.toResponseDTO(entity);
    }

    @Override
    public ServicioProfesionalResponseDTO findById(Long id) {
        ServicioProfesionalEntity entity = repository.findByIdWithRelations(id)
                .orElseThrow(() -> new ResourceNotFoundException("Servicio profesional no encontrado"));

        return mapper.toResponseDTO(entity);
    }

    @Override
    public List<ServicioProfesionalResponseDTO> findAll() {
        return repository.findAllActiveWithRelations()
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    @Override
    public void delete(Long id) {
        ServicioProfesionalEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Servicio profesional no encontrado"));
        entity.setEstatus("I");
        repository.save(entity);
    }
}
