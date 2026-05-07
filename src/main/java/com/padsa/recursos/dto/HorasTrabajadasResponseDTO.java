package com.padsa.recursos.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class HorasTrabajadasResponseDTO {

    private Long id;
    private String clave;
    private Long empleadoId;
    private String empleadoClave;
    private Long proyectoId;
    private String proyectoClave;
    private LocalDate fecha;
    private Short mes;
    private Short anio;
    private BigDecimal horas;
    private String descripcion;
    private String estatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
