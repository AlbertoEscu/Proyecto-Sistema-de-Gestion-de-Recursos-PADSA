package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.ProyectoRequestDTO;
import com.padsa.recursos.dto.ProyectoResponseDTO;
import com.padsa.recursos.model.entity.ProyectoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProyectoMapper {

    @Mapping(target = "clienteId", source = "cliente.id")
    @Mapping(target = "clienteClave", source = "cliente.clave")
    ProyectoResponseDTO toResponseDTO(ProyectoEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    ProyectoEntity toEntity(ProyectoRequestDTO requestDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    void updateEntityFromDTO(ProyectoRequestDTO requestDTO, @MappingTarget ProyectoEntity entity);
}