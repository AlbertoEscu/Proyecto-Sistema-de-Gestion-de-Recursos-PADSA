package com.padsa.recursos.dto;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Data
public class ProveedorRequestDTO {

    @NotBlank
    @Size(max = 50)
    private String clave;

    @NotNull
    private Long companiaId;

    @Size(max = 150)
    private String nombreCompleto;

    @Size(max = 18)
    private String curp;

    @Size(max = 13)
    private String rfc;

    @Size(max = 20)
    private String telefono;

    @Size(max = 100)
    private String email;

    @Size(max = 200)
    private String direccion;

    private Boolean tipoRecurso;

    @Size(max = 20)
    private String nss;

    @NotBlank
    @Pattern(regexp = "A|I", message = "El estatus debe ser 'A' o 'I'")
    private String estatus;
}
