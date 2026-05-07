package com.padsa.recursos.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ProyectoResponseDTO {

    private Long id;
    private String clave;
    private Long clienteId;
    private String clienteClave;
    private String nombre;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String jiraId;
    private String modalidad;
    private String director;
    private String gerente;
    private String areaNegocio;
    private Long horasEstimadas;
    private String estatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
