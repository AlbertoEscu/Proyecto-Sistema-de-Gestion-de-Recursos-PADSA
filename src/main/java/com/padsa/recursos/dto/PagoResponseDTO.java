package com.padsa.recursos.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PagoResponseDTO {

    private Long id;
    private String clave;
    private Long empleadoId;
    private String empleadoClave;
    private Long proyectoId;
    private String proyectoClave;
    private Short mes;
    private Short anio;
    private BigDecimal totalHoras;
    private BigDecimal tarifaHora;
    private BigDecimal montoTotal;
    private String estatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
