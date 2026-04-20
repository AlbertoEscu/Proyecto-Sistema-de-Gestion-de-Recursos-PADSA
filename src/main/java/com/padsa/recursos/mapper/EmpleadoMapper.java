package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.EmpleadoRequestDTO;
import com.padsa.recursos.dto.EmpleadoResponseDTO;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface EmpleadoMapper {

    @Mapping(target = "companiaId", source = "compania.id")
    @Mapping(target = "companiaClave", source = "compania.clave")
    @Mapping(target = "perfilId", source = "perfil.id")
    @Mapping(target = "perfilClave", source = "perfil.clave")
    EmpleadoResponseDTO toResponseDTO(EmpleadoEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "compania", ignore = true)
    @Mapping(target = "perfil", ignore = true)
    EmpleadoEntity toEntity(EmpleadoRequestDTO requestDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "compania", ignore = true)
    @Mapping(target = "perfil", ignore = true)
    void updateEntityFromDTO(EmpleadoRequestDTO requestDTO, @MappingTarget EmpleadoEntity entity);
}