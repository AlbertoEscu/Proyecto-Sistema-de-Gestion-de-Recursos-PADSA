package com.padsa.recursos.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "horas_mes_recurso", indexes = {
    @Index(name = "idx_hmr_fecha", columnList = "fecha"),
    @Index(name = "idx_hmr_empleado", columnList = "empleado_id"),
    @Index(name = "idx_hmr_proyecto", columnList = "proyecto_id")
})
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "hmr_id")),
    @AttributeOverride(name = "clave", column = @Column(name = "hmr_clave", length = 50, unique = true, nullable = false)),
    @AttributeOverride(name = "estatus", column = @Column(name = "estatus", length = 1, nullable = false))
})
@Data
@EqualsAndHashCode(callSuper = true)
public class HorasMesRecursoEntity extends BaseEntity {

    @Column(name = "proveedor", length = 100)
    private String proveedor;

    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empleado_id", nullable = false)
    private EmpleadoEntity empleado;

    @Column(name = "usuario_windows", length = 50)
    private String usuarioWindows;

    @Column(name = "nombre_profesional", length = 150)
    private String nombreProfesional;

    @Column(name = "axity_tribe", length = 100)
    private String axityTribe;

    @Column(name = "axity_squad", length = 100)
    private String axitySquad;

    @Column(name = "lead", length = 100)
    private String lead;

    @Column(name = "wm", length = 100)
    private String wm;

    @Column(name = "tech_lead", length = 100)
    private String techLead;

    /**
     * New combined field for Axity Squad Lead.
     * This field represents the combined value from the new Excel format.
     * Legacy fields (axitySquad, lead) are maintained for backward compatibility.
     * Future migration: Consider removing legacy fields after full adoption.
     */
    @Column(name = "axity_squad_lead", length = 100)
    private String axitySquadLead;

    /**
     * New combined field for WM Tech Lead.
     * This field represents the combined value from the new Excel format.
     * Legacy fields (wm, techLead) are maintained for backward compatibility.
     * Future migration: Consider removing legacy fields after full adoption.
     */
    @Column(name = "wm_tech_lead", length = 100)
    private String wmTechLead;

    @Column(name = "id_jira", length = 50)
    private String idJira;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proyecto_id", nullable = false)
    private ProyectoEntity proyecto;

    @Column(name = "nombre_proyecto", length = 150)
    private String nombreProyecto;

    @Column(name = "actividades", length = 500)
    private String actividades;

    @Column(name = "horas", precision = 10, scale = 2, nullable = false)
    private BigDecimal horas;

    @Column(name = "entregables", length = 500)
    private String entregables;

    @Column(name = "comentarios", length = 500)
    private String comentarios;
}
