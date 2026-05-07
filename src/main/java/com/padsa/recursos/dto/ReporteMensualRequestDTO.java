package com.padsa.recursos.dto;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ReporteMensualRequestDTO {

    @NotBlank
    @Size(max = 50)
    private String clave;

    private Long empleadoId;

    private LocalDate fecha;

    @Size(max = 50)
    private String usuarioWindows;

    @Size(max = 150)
    private String nombreProfesional;

    @Size(max = 150)
    private String proyectoNombre;

    @Size(max = 50)
    private String jiraId;

    private String actividades;

    private BigDecimal horas;

    private String entregables;

    private String comentarios;

    @NotBlank
    @Pattern(regexp = "A|I", message = "El estatus debe ser 'A' o 'I'")
    private String estatus;
}
