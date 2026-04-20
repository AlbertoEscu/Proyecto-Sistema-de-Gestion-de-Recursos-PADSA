package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.ReporteMensualRequestDTO;
import com.padsa.recursos.dto.ReporteMensualResponseDTO;
import com.padsa.recursos.model.entity.ReporteMensualEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ReporteMensualMapper {

    @Mapping(target = "empleadoId", source = "empleado.id")
    @Mapping(target = "empleadoClave", source = "empleado.clave")
    ReporteMensualResponseDTO toResponseDTO(ReporteMensualEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    ReporteMensualEntity toEntity(ReporteMensualRequestDTO requestDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    void updateEntityFromDTO(ReporteMensualRequestDTO requestDTO, @MappingTarget ReporteMensualEntity entity);
}