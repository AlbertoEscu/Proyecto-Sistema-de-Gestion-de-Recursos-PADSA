package com.padsa.recursos.dto;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

@Data
public class ProyectoRequestDTO {

    @NotBlank
    @Size(max = 50)
    private String clave;

    @NotNull
    private Long clienteId;

    @NotBlank
    @Size(max = 150)
    private String nombre;

    private LocalDate fechaInicio;

    private LocalDate fechaFin;

    @Size(max = 50)
    private String jiraId;

    @Size(max = 50)
    private String modalidad;

    @Size(max = 100)
    private String director;

    @Size(max = 100)
    private String gerente;

    @Size(max = 100)
    private String areaNegocio;

    private Long horasEstimadas;

    @NotBlank
    @Pattern(regexp = "A|I", message = "El estatus debe ser 'A' o 'I'")
    private String estatus;
}
