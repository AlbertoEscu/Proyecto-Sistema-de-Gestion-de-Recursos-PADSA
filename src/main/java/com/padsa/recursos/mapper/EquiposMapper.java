package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.EquiposRequestDTO;
import com.padsa.recursos.dto.EquiposResponseDTO;
import com.padsa.recursos.model.entity.EquiposEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface EquiposMapper {

    @Mapping(target = "empleadoId", source = "empleado.id")
    @Mapping(target = "empleadoClave", source = "empleado.clave")
    @Mapping(target = "empleadoNombre", source = "empleado.nombreCompleto")
    EquiposResponseDTO toResponseDTO(EquiposEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    EquiposEntity toEntity(EquiposRequestDTO requestDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    void updateEntityFromDTO(EquiposRequestDTO requestDTO, @MappingTarget EquiposEntity entity);
} 
