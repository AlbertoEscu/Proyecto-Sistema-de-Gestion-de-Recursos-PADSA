package com.padsa.recursos.service.impl;

import com.padsa.recursos.dto.EmpleadoRequestDTO;
import com.padsa.recursos.dto.EmpleadoResponseDTO;
import com.padsa.recursos.exception.BadRequestException;
import com.padsa.recursos.exception.ResourceNotFoundException;
import com.padsa.recursos.dto.EmpleadoCatalogoDTO;
import com.padsa.recursos.mapper.EmpleadoMapper;
import com.padsa.recursos.model.entity.CompaniaEntity;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import com.padsa.recursos.model.entity.PerfilEntity;
import com.padsa.recursos.repository.CompaniaRepository;
import com.padsa.recursos.repository.EmpleadoRepository;
import com.padsa.recursos.repository.PerfilRepository;
import com.padsa.recursos.repository.ValesRepository;
import com.padsa.recursos.service.EmpleadoService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmpleadoServiceImpl implements EmpleadoService {

    private final EmpleadoRepository repository;
    private final CompaniaRepository companiaRepository;
    private final PerfilRepository perfilRepository;
    private final ValesRepository valesRepository;
    private final EmpleadoMapper mapper;

    private static final String[] TIPOS_RECURSO_VALIDOS = { "Administrativo", "Tecnico" };

    private void validateTipoRecurso(String tipoRecurso) {
        if (tipoRecurso != null) {
            boolean isValid = false;
            for (String tipo : TIPOS_RECURSO_VALIDOS) {
                if (tipo.equals(tipoRecurso)) {
                    isValid = true;
                    break;
                }
            }
            if (!isValid) {
                throw new BadRequestException("tipoRecurso debe ser 'Administrativo' o 'Tecnico'");
            }
        }
    }

    private EmpleadoResponseDTO enrichEmpleadoResponseDTO(EmpleadoResponseDTO dto, Long empleadoId) {
        // Cargar el número de tarjeta del último vale activo del empleado
        valesRepository.findByEmpleadoId(empleadoId).stream()
            .filter(v -> "A".equals(v.getEstatus()))
            .findFirst()
            .ifPresent(vale -> dto.setNumeroTarjeta(vale.getNumeroTarjeta()));
        return dto;
    }

    @Override
    public EmpleadoResponseDTO create(EmpleadoRequestDTO request) {

        if (repository.existsByClave(request.getClave())) {
            throw new BadRequestException("Clave ya existe");
        }

        validateTipoRecurso(request.getTipoRecurso());

        EmpleadoEntity entity = mapper.toEntity(request);

        if (entity.getEstatus() == null) {
            entity.setEstatus("A");
        }

        if (request.getCompaniaId() != null) {
            CompaniaEntity compania = companiaRepository.findById(request.getCompaniaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Compania no encontrada"));
            entity.setCompania(compania);
        }

        if (request.getPerfilId() != null) {
            PerfilEntity perfil = perfilRepository.findById(request.getPerfilId())
                    .orElseThrow(() -> new ResourceNotFoundException("Perfil no encontrado"));
            entity.setPerfil(perfil);
        }

        entity = repository.save(entity);
        EmpleadoResponseDTO response = mapper.toResponseDTO(entity);
        return enrichEmpleadoResponseDTO(response, entity.getId());
    }

    @Transactional
    @Override
    public EmpleadoResponseDTO update(Long id, EmpleadoRequestDTO request) {

        EmpleadoEntity entity = repository.findByIdWithRelations(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado"));

        if (!entity.getClave().equals(request.getClave()) && repository.existsByClave(request.getClave())) {
            throw new BadRequestException("Clave ya existe");
        }

        validateTipoRecurso(request.getTipoRecurso());

        mapper.updateEntityFromDTO(request, entity);

        if (request.getCompaniaId() != null) {
            CompaniaEntity compania = companiaRepository.findById(request.getCompaniaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Compania no encontrada"));
            entity.setCompania(compania);
        }

        if (request.getPerfilId() != null) {
            PerfilEntity perfil = perfilRepository.findById(request.getPerfilId())
                    .orElseThrow(() -> new ResourceNotFoundException("Perfil no encontrado"));
            entity.setPerfil(perfil);
        }

        entity = repository.save(entity);

        EmpleadoResponseDTO response = mapper.toResponseDTO(entity);
        return enrichEmpleadoResponseDTO(response, entity.getId());
    }

    @Override
    public EmpleadoResponseDTO findById(Long id) {

        EmpleadoEntity entity = repository.findByIdWithRelations(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado"));

        EmpleadoResponseDTO response = mapper.toResponseDTO(entity);
        return enrichEmpleadoResponseDTO(response, id);
    }

    @Override
    public List<EmpleadoResponseDTO> findAll() {

        return repository.findAllWithRelations().stream() // ✅ AQUÍ ESTÁ LA CLAVE
                .filter(e -> "A".equals(e.getEstatus()))
                .map(mapper::toResponseDTO)
                .map(dto -> enrichEmpleadoResponseDTO(dto, dto.getId()))
                .toList();
    }

    @Override
    public List<EmpleadoCatalogoDTO> findCatalogo() {
        return repository.findCatalogo();
    }

    @Override
    public void delete(Long id) {

        EmpleadoEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado"));

        entity.setEstatus("I");
        repository.save(entity);
    }

}


