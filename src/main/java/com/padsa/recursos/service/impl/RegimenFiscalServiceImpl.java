package com.padsa.recursos.service.impl;

import com.padsa.recursos.dto.RegimenFiscalRequestDTO;
import com.padsa.recursos.dto.RegimenFiscalResponseDTO;
import com.padsa.recursos.exception.BadRequestException;
import com.padsa.recursos.exception.ResourceNotFoundException;
import com.padsa.recursos.mapper.RegimenFiscalMapper;
import com.padsa.recursos.model.entity.RegimenFiscalEntity;
import com.padsa.recursos.repository.RegimenFiscalRepository;
import com.padsa.recursos.service.RegimenFiscalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RegimenFiscalServiceImpl implements RegimenFiscalService {

    private final RegimenFiscalRepository repository;
    private final RegimenFiscalMapper mapper;

    @Override
    public RegimenFiscalResponseDTO create(RegimenFiscalRequestDTO request) {
        if (repository.existsByClave(request.getClave())) {
            throw new BadRequestException("Clave ya existe");
        }

        RegimenFiscalEntity entity = mapper.toEntity(request);

        if (entity.getEstatus() == null) {
            entity.setEstatus("A");
        }

        entity = repository.save(entity);
        return mapper.toResponseDTO(entity);
    }

    @Override
    public RegimenFiscalResponseDTO update(Long id, RegimenFiscalRequestDTO request) {
        RegimenFiscalEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Regimen fiscal no encontrado"));

        if (!entity.getClave().equals(request.getClave()) && repository.existsByClave(request.getClave())) {
            throw new BadRequestException("Clave ya existe");
        }

        mapper.updateEntityFromDTO(request, entity);

        entity = repository.save(entity);
        return mapper.toResponseDTO(entity);
    }

    @Override
    public RegimenFiscalResponseDTO findById(Long id) {
        RegimenFiscalEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Regimen fiscal no encontrado"));

        return mapper.toResponseDTO(entity);
    }

    @Override
    public List<RegimenFiscalResponseDTO> findAll() {
        return repository.findAllByEstatus("A")
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    @Override
    public void delete(Long id) {
        RegimenFiscalEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Regimen fiscal no encontrado"));

        entity.setEstatus("I");
        repository.save(entity);
    }
}
