package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.ServicioProfesionalRequestDTO;
import com.padsa.recursos.dto.ServicioProfesionalResponseDTO;
import com.padsa.recursos.model.entity.ServicioProfesionalEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ServicioProfesionalMapper {

    @Mapping(target = "empleadoId", source = "empleado.id")
    @Mapping(target = "empleadoClave", source = "empleado.clave")
    @Mapping(target = "empleadoNombreCompleto", source = "empleado.nombreCompleto")
    @Mapping(target = "regimenFiscalId", source = "regimenFiscal.id")
    @Mapping(target = "regimenFiscalClave", source = "regimenFiscal.clave")
    @Mapping(target = "regimenFiscalDescripcion", source = "regimenFiscal.descripcion")
    ServicioProfesionalResponseDTO toResponseDTO(ServicioProfesionalEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    @Mapping(target = "regimenFiscal", ignore = true)
    ServicioProfesionalEntity toEntity(ServicioProfesionalRequestDTO requestDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    @Mapping(target = "regimenFiscal", ignore = true)
    void updateEntityFromDTO(ServicioProfesionalRequestDTO requestDTO, @MappingTarget ServicioProfesionalEntity entity);
}
