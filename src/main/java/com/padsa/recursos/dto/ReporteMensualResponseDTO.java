package com.padsa.recursos.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ReporteMensualResponseDTO {

    // ============ IDENTIDAD ============
    private Long id;
    private String clave;
    private String estatus;

    // ============ EMPLEADO ============
    private Long empleadoId;
    private String nombreEmpleado;
    private String rfc;
    private String email;

    // ============ PROYECTO ============
    private Long proyectoId;
    private String proyectoNombre;
    private String jiraId;

    // ============ FECHA ============
    private LocalDate fecha;
    private Short mes;
    private Short anio;

    // ============ COMPAÑÍA ============
    private Long companiaId;
    private String compania;

    // ============ HORAS Y COSTOS ============
    private BigDecimal horasTrabajadas;
    private BigDecimal tarifaHora;
    private BigDecimal montoTotal;

    // ============ REFERENCIA ============
    private Long horId;
    private String descripcion;

    // ============ AUDITORÍA ============
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
