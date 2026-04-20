package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.PagoRequestDTO;
import com.padsa.recursos.dto.PagoResponseDTO;
import com.padsa.recursos.model.entity.PagoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PagoMapper {

    @Mapping(target = "empleadoId", source = "empleado.id")
    @Mapping(target = "empleadoClave", source = "empleado.clave")
    @Mapping(target = "proyectoId", source = "proyecto.id")
    @Mapping(target = "proyectoClave", source = "proyecto.clave")
    PagoResponseDTO toResponseDTO(PagoEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    PagoEntity toEntity(PagoRequestDTO requestDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    void updateEntityFromDTO(PagoRequestDTO requestDTO, @MappingTarget PagoEntity entity);
}