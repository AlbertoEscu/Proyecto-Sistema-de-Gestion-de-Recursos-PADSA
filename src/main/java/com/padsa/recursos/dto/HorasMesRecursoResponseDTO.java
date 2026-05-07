package com.padsa.recursos.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class HorasMesRecursoResponseDTO {

    private Long id;
    private String clave;
    private String proveedor;
    private LocalDate fecha;

    // Empleado relationship
    private Long empleadoId;
    private String empleadoClave;

    private String usuarioWindows;
    private String nombreProfesional;
    private String axityTribe;
    private String axitySquad;
    private String lead;
    private String wm;
    private String techLead;

    /**
     * New combined field for Axity Squad Lead.
     * Represents the combined value from the new Excel format.
     * Legacy fields (axitySquad, lead) are maintained for backward compatibility.
     */
    private String axitySquadLead;

    /**
     * New combined field for WM Tech Lead.
     * Represents the combined value from the new Excel format.
     * Legacy fields (wm, techLead) are maintained for backward compatibility.
     */
    private String wmTechLead;

    private String idJira;

    // Proyecto relationship
    private Long proyectoId;
    private String proyectoClave;

    private String nombreProyecto;
    private String actividades;
    private BigDecimal horas;
    private String entregables;
    private String comentarios;

    // Auditing fields
    private String estatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
