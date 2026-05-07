package com.padsa.recursos.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LiderPorCompaniaResponseDTO {

    private Long id;
    private String clave;
    private Long empleadoId;
    private String empleadoClave;
    private Long companiaId;
    private String companiaClave;
    private String tipoLider;
    private String estatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
