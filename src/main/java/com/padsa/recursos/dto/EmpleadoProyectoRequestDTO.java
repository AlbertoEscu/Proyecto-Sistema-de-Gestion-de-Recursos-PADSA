package com.padsa.recursos.dto;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Data
public class EmpleadoProyectoRequestDTO {

    @NotBlank
    @Size(max = 50)
    private String clave;

    @NotNull
    private Long empleadoId;

    @NotNull
    private Long proyectoId;

    @NotBlank
    @Pattern(regexp = "A|I", message = "El estatus debe ser 'A' o 'I'")
    private String estatus;
}
