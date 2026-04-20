package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.UsuarioRequestDTO;
import com.padsa.recursos.dto.UsuarioResponseDTO;
import com.padsa.recursos.model.entity.UsuarioEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

/**
 * Mapper para la entidad Usuario
 * Convierte entre UsuarioEntity y DTOs usando MapStruct
 * 
 * Mapeos:
 * - UsuarioRequestDTO → UsuarioEntity: Excluye campos de auditoría (se generan automáticamente)
 * - UsuarioEntity → UsuarioResponseDTO: Incluye todos los campos
 */
@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    /**
     * Convierte UsuarioRequestDTO a UsuarioEntity
     * Los campos de auditoría (id, createdAt, updatedAt, createdBy, updatedBy, estatus)
     * se ignoran porque se generan/actualizan automáticamente por Spring Data JPA Auditing
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    UsuarioEntity toEntity(UsuarioRequestDTO dto);

    /**
     * Convierte UsuarioEntity a UsuarioResponseDTO
     * Incluye todos los campos incluyendo auditoría
     */
    UsuarioResponseDTO toResponseDTO(UsuarioEntity entity);

    /**
     * Actualiza una UsuarioEntity desde UsuarioRequestDTO
     * Los campos de auditoría se ignoran para que se actualicen automáticamente
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    void updateEntityFromDTO(UsuarioRequestDTO dto, @MappingTarget UsuarioEntity entity);
}
