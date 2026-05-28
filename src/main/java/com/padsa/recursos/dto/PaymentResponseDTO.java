package com.padsa.recursos.dto;

import com.padsa.recursos.model.enums.PaymentStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PaymentResponseDTO {

    private Long id;
    private String clave;

    private Long empleadoId;
    private String empleadoClave;
    private String empleadoNombreCompleto;

    private Long proyectoId;
    private String proyectoClave;
    private String proyectoNombre;

    private Short mes;
    private Short anio;
    private BigDecimal horasTrabajadas;
    private BigDecimal tarifaHora;
    private BigDecimal descuento;
    private BigDecimal montoFinal;
    private String tarifaAplicada;
    private String numeroFactura;
    private String oc;
    private String va;
    private PaymentStatus status;
    private String estatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
