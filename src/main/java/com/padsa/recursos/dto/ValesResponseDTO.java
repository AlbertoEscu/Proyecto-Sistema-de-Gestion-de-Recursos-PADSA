package com.padsa.recursos.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ValesResponseDTO {

    private Long id;
    private String clave;

    private Long empleadoId;
    private String empleadoClave;
    private String empleadoNombre;

    private String lote;
    private String numeroTarjeta;
    private LocalDate fechaEntrega;

    private String estatus;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
