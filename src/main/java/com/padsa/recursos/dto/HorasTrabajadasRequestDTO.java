package com.padsa.recursos.dto;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class HorasTrabajadasRequestDTO {

    @NotBlank
    @Size(max = 50)
    private String clave;

    @NotNull
    private Long empleadoId;

    @NotNull
    private Long proyectoId;

    private LocalDate fecha;

    private Short mes;

    private Short anio;

    private BigDecimal horas;

    @Size(max = 200)
    private String descripcion;

    @NotBlank
    @Pattern(regexp = "A|I", message = "El estatus debe ser 'A' o 'I'")
    private String estatus;
}
