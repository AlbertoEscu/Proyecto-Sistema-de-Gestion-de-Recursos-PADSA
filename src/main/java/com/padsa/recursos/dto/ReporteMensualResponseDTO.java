package com.padsa.recursos.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ReporteMensualResponseDTO {

    private Long id;
    private String clave;
    private Long empleadoId;
    private String empleadoClave;
    private LocalDate fecha;
    private String usuarioWindows;
    private String nombreProfesional;
    private String proyectoNombre;
    private String jiraId;
    private String actividades;
    private BigDecimal horas;
    private String entregables;
    private String comentarios;
    private String estatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}