package com.padsa.recursos.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EmpleadoProyectoResponseDTO {

    private Long id;
    private String clave;
    private Long empleadoId;
    private String empleadoClave;
    private Long proyectoId;
    private String proyectoClave;
    private String estatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
