package com.padsa.recursos.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO de respuesta para Tarifas
 * Incluye todos los campos incluyendo auditoría
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TarifaResponseDTO {

    // ============ CAMPOS BÁSICOS ============

    private Long id;

    private String clave;

    // ============ RELACIONES (COMO IDS Y CLAVES) ============

    private Long proyectoId;

    private String proyectoClave;

    private Long empleadoId;

    private String empleadoClave;

    // ============ CAMPOS DE TARIFA ============

    private BigDecimal tarifaHora;

    private BigDecimal tarifaAlianza;

    private BigDecimal tarifaAxity;

    private BigDecimal nivelDescuento;

    // ============ NUEVOS CAMPOS ============

    private String equipoAlianza;

    private LocalDate fechaAsignacionEquipo;

    private LocalDate fechaArrendamiento;

    private BigDecimal montoEstimadoCobro;

    private BigDecimal montoEstimadoCobro2;

    private BigDecimal montoEstimadoCobro3;

    private BigDecimal montoRealFacturar;

    // ============ AUDITORÍA ============

    private String estatus;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private String createdBy;

    private String updatedBy;

    // Nota: fechaUltimaModificacion se mapea desde updatedAt
    // usuarioModificacion se mapea desde updatedBy
}
