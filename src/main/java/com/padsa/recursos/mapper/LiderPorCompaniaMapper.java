package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.LiderPorCompaniaRequestDTO;
import com.padsa.recursos.dto.LiderPorCompaniaResponseDTO;
import com.padsa.recursos.model.entity.LiderPorCompaniaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface LiderPorCompaniaMapper {

    @Mapping(target = "empleadoId", source = "empleado.id")
    @Mapping(target = "empleadoClave", source = "empleado.clave")
    @Mapping(target = "companiaId", source = "compania.id")
    @Mapping(target = "companiaClave", source = "compania.clave")
    LiderPorCompaniaResponseDTO toResponseDTO(LiderPorCompaniaEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    @Mapping(target = "compania", ignore = true)
    LiderPorCompaniaEntity toEntity(LiderPorCompaniaRequestDTO requestDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    @Mapping(target = "compania", ignore = true)
    void updateEntityFromDTO(LiderPorCompaniaRequestDTO requestDTO, @MappingTarget LiderPorCompaniaEntity entity);
}