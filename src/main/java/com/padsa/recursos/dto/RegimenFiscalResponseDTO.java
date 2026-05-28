package com.padsa.recursos.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * DTO de respuesta para Regímenes Fiscales.
 */
@Data
public class RegimenFiscalResponseDTO {

    private Long id;
    private String clave;
    private String descripcion;
    private String estatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
