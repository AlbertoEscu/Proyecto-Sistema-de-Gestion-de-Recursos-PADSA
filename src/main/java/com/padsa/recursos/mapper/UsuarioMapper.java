package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.UsuarioRequestDTO;
import com.padsa.recursos.dto.UsuarioResponseDTO;
import com.padsa.recursos.model.entity.UsuarioEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

/**
 * Mapper para la entidad Usuario
 * Convierte entre UsuarioEntity y DTOs
 */
@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    /**
     * Convierte UsuarioRequestDTO a UsuarioEntity
     */
    UsuarioEntity toEntity(UsuarioRequestDTO dto);

    /**
     * Convierte UsuarioEntity a UsuarioResponseDTO
     */
    UsuarioResponseDTO toResponseDTO(UsuarioEntity entity);

    /**
     * Actualiza una UsuarioEntity desde UsuarioRequestDTO
     */
    void updateEntityFromDTO(UsuarioRequestDTO dto, @MappingTarget UsuarioEntity entity);
}
