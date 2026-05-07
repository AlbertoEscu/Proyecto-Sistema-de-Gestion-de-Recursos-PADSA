package com.padsa.recursos.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class VacacionResponseDTO {

    private Long id;
    private String clave;
    private Long empleadoId;
    private String empleadoClave;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Integer dias;
    private String descripcion;
    private String estatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
