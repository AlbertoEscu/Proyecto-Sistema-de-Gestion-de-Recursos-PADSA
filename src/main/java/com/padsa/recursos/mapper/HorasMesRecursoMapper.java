package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.HorasMesRecursoRequestDTO;
import com.padsa.recursos.dto.HorasMesRecursoResponseDTO;
import com.padsa.recursos.model.entity.HorasMesRecursoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;


@Mapper(componentModel = "spring")
public interface HorasMesRecursoMapper {

    @Mapping(target = "empleadoId", source = "empleado.id")
    @Mapping(target = "empleadoClave", source = "empleado.clave")
    @Mapping(target = "proyectoId", source = "proyecto.id")
    @Mapping(target = "proyectoClave", source = "proyecto.clave")
    HorasMesRecursoResponseDTO toResponseDTO(HorasMesRecursoEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    HorasMesRecursoEntity toEntity(HorasMesRecursoRequestDTO requestDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "estatus", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    void updateEntityFromDTO(HorasMesRecursoRequestDTO requestDTO, @MappingTarget HorasMesRecursoEntity entity);
}