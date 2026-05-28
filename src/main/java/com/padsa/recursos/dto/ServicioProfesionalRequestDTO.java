package com.padsa.recursos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ServicioProfesionalRequestDTO {

    @NotBlank
    @Size(max = 50)
    private String clave;

    @NotNull
    private Long empleadoId;

    private Long regimenFiscalId;

    private BigDecimal subtotal;

    private BigDecimal ivaTrasladado;

    private BigDecimal ivaRetenido;

    private BigDecimal isr;

    private BigDecimal total;

    @Pattern(regexp = "A|I", message = "El estatus debe ser A (Activo) o I (Inactivo)")
    private String estatus;
}
