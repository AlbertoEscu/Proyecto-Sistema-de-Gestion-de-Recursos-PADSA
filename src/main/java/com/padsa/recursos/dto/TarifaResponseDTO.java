package com.padsa.recursos.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class TarifaResponseDTO {

    private Long id;
    private String clave;
    private Long proyectoId;
    private String proyectoClave;
    private Long empleadoId;
    private String empleadoClave;
    private BigDecimal tarifaHora;
    private BigDecimal tarifaAlianza;
    private BigDecimal tarifaAxity;
    private BigDecimal nivelDescuento;
    private String estatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}