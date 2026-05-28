package com.padsa.recursos.mapper;

import com.padsa.recursos.dto.PaymentRequestDTO;
import com.padsa.recursos.dto.PaymentResponseDTO;
import com.padsa.recursos.model.entity.PaymentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    @Mapping(target = "empleadoId", source = "empleado.id")
    @Mapping(target = "empleadoClave", source = "empleado.clave")
    @Mapping(target = "empleadoNombreCompleto", source = "empleado.nombreCompleto")
    @Mapping(target = "proyectoId", source = "proyecto.id")
    @Mapping(target = "proyectoClave", source = "proyecto.clave")
    @Mapping(target = "proyectoNombre", source = "proyecto.nombre")
    PaymentResponseDTO toResponseDTO(PaymentEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    PaymentEntity toEntity(PaymentRequestDTO requestDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "empleado", ignore = true)
    @Mapping(target = "proyecto", ignore = true)
    void updateEntityFromDTO(PaymentRequestDTO requestDTO, @MappingTarget PaymentEntity entity);
}
