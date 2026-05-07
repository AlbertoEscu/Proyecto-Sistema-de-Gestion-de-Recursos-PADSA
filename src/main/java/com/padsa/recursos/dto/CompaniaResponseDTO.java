package com.padsa.recursos.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CompaniaResponseDTO {

    private Long id;
    private String clave;
    private String nombre;
    private String rfc;
    private String direccionFiscal;
    private String estatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
