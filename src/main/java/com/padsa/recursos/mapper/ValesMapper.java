package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.ValesRequestDTO;
import com.padsa.recursos.dto.ValesResponseDTO;
import com.padsa.recursos.model.entity.ValesEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ValesMapper {

    @Mapping(target = "empleadoId", source = "empleado.id")
    @Mapping(target = "empleadoClave", source = "empleado.clave")
    @Mapping(target = "empleadoNombre", source = "empleado.nombreCompleto")
    ValesResponseDTO toResponseDTO(ValesEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    ValesEntity toEntity(ValesRequestDTO requestDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    void updateEntityFromDTO(ValesRequestDTO requestDTO, @MappingTarget ValesEntity entity);
}
