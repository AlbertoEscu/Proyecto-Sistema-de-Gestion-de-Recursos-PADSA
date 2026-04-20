package com.padsa.recursos.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "reporte_mensual")
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "rep_id")),
    @AttributeOverride(name = "clave", column = @Column(name = "rep_clave", length = 50, unique = true, nullable = false)),
    @AttributeOverride(name = "estatus", column = @Column(name = "estatus", length = 1, nullable = false))
})
@Data
@EqualsAndHashCode(callSuper = true)
public class ReporteMensualEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empleado_id")
    private EmpleadoEntity empleado;

    @Column(name = "fecha")
    private LocalDate fecha;

    @Column(name = "usuario_windows", length = 50)
    private String usuarioWindows;

    @Column(name = "nombre_profesional", length = 150)
    private String nombreProfesional;

    @Column(name = "proyecto_nombre", length = 150)
    private String proyectoNombre;

    @Column(name = "jira_id", length = 50)
    private String jiraId;

    @Column(name = "actividades", columnDefinition = "TEXT")
    private String actividades;

    @Column(name = "horas", precision = 10, scale = 2)
    private BigDecimal horas;

    @Column(name = "entregables", columnDefinition = "TEXT")
    private String entregables;

    @Column(name = "comentarios", columnDefinition = "TEXT")
    private String comentarios;
}