package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.ProveedorRequestDTO;
import com.padsa.recursos.dto.ProveedorResponseDTO;
import com.padsa.recursos.model.entity.ProveedorEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProveedorMapper {

    @Mapping(target = "companiaId", source = "compania.id")
    @Mapping(target = "companiaClave", source = "compania.clave")
    ProveedorResponseDTO toResponseDTO(ProveedorEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "compania", ignore = true)
    ProveedorEntity toEntity(ProveedorRequestDTO requestDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "compania", ignore = true)
    void updateEntityFromDTO(ProveedorRequestDTO requestDTO, @MappingTarget ProveedorEntity entity);
}