package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.ReporteMensualRequestDTO;
import com.padsa.recursos.dto.ReporteMensualResponseDTO;
import com.padsa.recursos.model.entity.ReporteMensualEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ReporteMensualMapper {

    // =========================
    // ENTITY → DTO
    // =========================
    @Mapping(source = "empleado.id", target = "empleadoId")
    @Mapping(source = "proyecto.id", target = "proyectoId")

    ReporteMensualResponseDTO toResponseDTO(ReporteMensualEntity entity);

    // =========================
    // DTO → ENTITY (CREAR)
    // =========================
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "clave", ignore = true)
    @Mapping(target = "estatus", ignore = true)

    @Mapping(target = "empleado", ignore = true)
    @Mapping(target = "proyecto", ignore = true)

    @Mapping(target = "nombreEmpleado", ignore = true)
    @Mapping(target = "rfc", ignore = true)
    @Mapping(target = "email", ignore = true)

    @Mapping(target = "proyectoNombre", ignore = true)
    @Mapping(target = "jiraId", ignore = true)

    @Mapping(target = "companiaId", ignore = true)
    @Mapping(target = "compania", ignore = true)

    @Mapping(target = "horasTrabajadas", ignore = true)
    @Mapping(target = "tarifaHora", ignore = true)
    @Mapping(target = "montoTotal", ignore = true)

    @Mapping(target = "horId", ignore = true)
    @Mapping(target = "descripcion", ignore = true)

    @Mapping(target = "fecha", ignore = true)
    @Mapping(target = "mes", ignore = true)
    @Mapping(target = "anio", ignore = true)

    ReporteMensualEntity toEntity(ReporteMensualRequestDTO requestDTO);

    // =========================
    // UPDATE ENTITY
    // =========================
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "clave", ignore = true)
    @Mapping(target = "estatus", ignore = true)

    @Mapping(target = "empleado", ignore = true)
    @Mapping(target = "proyecto", ignore = true)

    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)

    void updateEntityFromDTO(ReporteMensualRequestDTO requestDTO,
                             @MappingTarget ReporteMensualEntity entity);
}