package com.padsa.recursos.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ServicioProfesionalResponseDTO {

    private Long id;
    private String clave;
    private Long empleadoId;
    private String empleadoClave;
    private String empleadoNombreCompleto;
    private Long regimenFiscalId;
    private String regimenFiscalClave;
    private String regimenFiscalDescripcion;
    private BigDecimal subtotal;
    private BigDecimal ivaTrasladado;
    private BigDecimal ivaRetenido;
    private BigDecimal isr;
    private BigDecimal total;
    private String estatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
