package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.TarifaRequestDTO;
import com.padsa.recursos.dto.TarifaResponseDTO;
import com.padsa.recursos.model.entity.TarifaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TarifaMapper {

    @Mapping(target = "proyectoId", source = "proyecto.id")
    @Mapping(target = "proyectoClave", source = "proyecto.clave")
    @Mapping(target = "empleadoId", source = "empleado.id")
    @Mapping(target = "empleadoClave", source = "empleado.clave")
    TarifaResponseDTO toResponseDTO(TarifaEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    TarifaEntity toEntity(TarifaRequestDTO requestDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    void updateEntityFromDTO(TarifaRequestDTO requestDTO, @MappingTarget TarifaEntity entity);
}