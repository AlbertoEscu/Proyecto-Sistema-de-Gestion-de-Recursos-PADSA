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

    // ============ RELACIONES ============

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empleado_id", nullable = false)
    private EmpleadoEntity empleado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proyecto_id", nullable = false)
    private ProyectoEntity proyecto;

    // ============ FECHA BASE ============

    @Column(name = "fecha")
    private LocalDate fecha;

    @Column(name = "mes", nullable = false)
    private Short mes;

    @Column(name = "anio", nullable = false)
    private Short anio;

    // ============ DATOS ENRIQUECIDOS EMPLEADO ============

    @Column(name = "nombre_empleado", length = 150)
    private String nombreEmpleado;

    @Column(name = "rfc", length = 20)
    private String rfc;

    @Column(name = "email", length = 100)
    private String email;

    // ============ DATOS PROYECTO ============

    @Column(name = "proyecto_nombre", length = 150)
    private String proyectoNombre;

    @Column(name = "jira_id", length = 50)
    private String jiraId;

    // ============ COMPANIA ============

    @Column(name = "compania_id")
    private Long companiaId;

    @Column(name = "compania", length = 150)
    private String compania;

    // ============ HORAS Y COSTOS ============

    @Column(name = "horas_trabajadas", precision = 10, scale = 2)
    private BigDecimal horasTrabajadas;

    @Column(name = "tarifa_hora", precision = 10, scale = 2)
    private BigDecimal tarifaHora;

    @Column(name = "monto_total", precision = 12, scale = 2)
    private BigDecimal montoTotal;

    // ============ REFERENCIA ============

    @Column(name = "hor_id")
    private Long horId;

    // ============ DESCRIPCIÓN ============

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;
}
