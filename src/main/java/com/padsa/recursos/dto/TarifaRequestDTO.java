package com.padsa.recursos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO de solicitud para crear o actualizar Tarifas
 * No incluye campos de auditoría ni ID (se generan automáticamente)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TarifaRequestDTO {

    // ============ CAMPOS OBLIGATORIOS ============

    @NotBlank
    @Size(max = 50)
    private String clave;

    @NotNull
    private Long proyectoId;

    @NotNull
    private Long empleadoId;

    // ============ CAMPOS DE TARIFA ============

    private BigDecimal tarifaHora;

    private BigDecimal tarifaAlianza;

    private BigDecimal tarifaAxity;

    private BigDecimal nivelDescuento;

    // ============ NUEVOS CAMPOS ============

    @Size(max = 100)
    private String equipoAlianza;

    private LocalDate fechaAsignacionEquipo;

    private LocalDate fechaArrendamiento;

    private BigDecimal montoEstimadoCobro;

    private BigDecimal montoEstimadoCobro2;

    private BigDecimal montoEstimadoCobro3;

    private BigDecimal montoRealFacturar;

        // ============ ESTATUS (NUEVO) ============

    @Pattern(regexp = "A|I", message = "El estatus debe ser A (Activo) o I (Inactivo)")
    private String estatus;

    // Nota: fechaUltimaModificacion y usuarioModificacion se generan automáticamente por auditoría
}
