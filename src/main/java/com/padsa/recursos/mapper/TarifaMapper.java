package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.TarifaRequestDTO;
import com.padsa.recursos.dto.TarifaResponseDTO;
import com.padsa.recursos.model.entity.TarifaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

/**
 * Mapper para la entidad Tarifa
 * Convierte entre TarifaEntity y DTOs usando MapStruct
 */
@Mapper(componentModel = "spring")
public interface TarifaMapper {

    /**
     * Convierte TarifaEntity a TarifaResponseDTO
     * Mapea relaciones extrayendo ID y clave
     */
    @Mapping(target = "proyectoId", source = "proyecto.id")
    @Mapping(target = "proyectoClave", source = "proyecto.clave")
    @Mapping(target = "empleadoId", source = "empleado.id")
    @Mapping(target = "empleadoClave", source = "empleado.clave")
    TarifaResponseDTO toResponseDTO(TarifaEntity entity);

    /**
     * Convierte TarifaRequestDTO a TarifaEntity
     * Ignora campos de auditoría y relaciones (se asignan en el servicio)
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    @Mapping(target = "fechaUltimaModificacion", ignore = true)
    @Mapping(target = "usuarioModificacion", ignore = true)
    TarifaEntity toEntity(TarifaRequestDTO requestDTO);

    /**
     * Actualiza una TarifaEntity desde TarifaRequestDTO
     * Mantiene campos de auditoría y relaciones sin cambios
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    @Mapping(target = "fechaUltimaModificacion", ignore = true)
    @Mapping(target = "usuarioModificacion", ignore = true)
    void updateEntityFromDTO(TarifaRequestDTO requestDTO, @MappingTarget TarifaEntity entity);
}