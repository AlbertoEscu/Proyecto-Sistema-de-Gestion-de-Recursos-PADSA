package com.padsa.recursos.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class HorasMesRecursoRequestDTO {

    @NotBlank
    @Size(max = 50)
    private String clave;

    @Size(max = 100)
    private String proveedor;

    @NotNull
    private LocalDate fecha;

    @NotNull
    private Long empleadoId;

    @Size(max = 50)
    private String usuarioWindows;

    @Size(max = 150)
    private String nombreProfesional;

    @Size(max = 100)
    private String axityTribe;

    @Size(max = 100)
    private String axitySquad;

    @Size(max = 100)
    private String lead;

    @Size(max = 100)
    private String wm;

    @Size(max = 100)
    private String techLead;

    /**
     * New combined field for Axity Squad Lead.
     * Represents the combined value from the new Excel format.
     * Legacy fields (axitySquad, lead) are maintained for backward compatibility.
     */
    @Size(max = 100)
    private String axitySquadLead;

    /**
     * New combined field for WM Tech Lead.
     * Represents the combined value from the new Excel format.
     * Legacy fields (wm, techLead) are maintained for backward compatibility.
     */
    @Size(max = 100)
    private String wmTechLead;

    @Size(max = 50)
    private String idJira;

    @NotNull
    private Long proyectoId;

    @Size(max = 150)
    private String nombreProyecto;

    @Size(max = 500)
    private String actividades;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal horas;

    @Size(max = 500)
    private String entregables;

    @Size(max = 500)
    private String comentarios;

    @NotBlank
    @Pattern(regexp = "A|I", message = "El estatus debe ser 'A' o 'I'")
    private String estatus;
}
