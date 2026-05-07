package com.padsa.recursos.dto;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Data
public class PerfilRequestDTO {

    @NotBlank
    @Size(max = 50)
    private String clave;

    @NotBlank
    @Size(max = 100)
    private String nombre;

    @Size(max = 200)
    private String descripcion;

    @NotBlank
    @Pattern(regexp = "A|I", message = "El estatus debe ser 'A' o 'I'")
    private String estatus;
}
