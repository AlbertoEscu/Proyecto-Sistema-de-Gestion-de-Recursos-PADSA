package com.padsa.recursos.dto;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

@Data
public class TarifaRequestDTO {

    @NotBlank
    @Size(max = 50)
    private String clave;

    @NotNull
    private Long proyectoId;

    @NotNull
    private Long empleadoId;

    private BigDecimal tarifaHora;

    private BigDecimal tarifaAlianza;

    private BigDecimal tarifaAxity;

    private BigDecimal nivelDescuento;
}