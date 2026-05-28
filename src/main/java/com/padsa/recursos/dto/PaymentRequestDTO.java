package com.padsa.recursos.dto;

import com.padsa.recursos.model.enums.PaymentStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentRequestDTO {

    @NotBlank
    @Size(max = 50)
    private String clave;

    @NotNull
    private Long empleadoId;

    @NotNull
    private Long proyectoId;

    @NotNull
    private Short mes;

    @NotNull
    private Short anio;

    @NotNull
    private BigDecimal horasTrabajadas;

    @NotNull
    private BigDecimal tarifaHora;

    private BigDecimal descuento;

    private BigDecimal montoFinal;

    @Size(max = 100)
    private String tarifaAplicada;

    @Size(max = 100)
    private String numeroFactura;

    @Size(max = 100)
    private String oc;

    @Size(max = 100)
    private String va;

    private PaymentStatus status;

    @Pattern(regexp = "A|I", message = "El estatus debe ser 'A' o 'I'")
    private String estatus;
}
