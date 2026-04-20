package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.PerfilRequestDTO;
import com.padsa.recursos.dto.PerfilResponseDTO;
import com.padsa.recursos.model.entity.PerfilEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PerfilMapper {

    PerfilResponseDTO toResponseDTO(PerfilEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    PerfilEntity toEntity(PerfilRequestDTO requestDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    void updateEntityFromDTO(PerfilRequestDTO requestDTO, @MappingTarget PerfilEntity entity);
}