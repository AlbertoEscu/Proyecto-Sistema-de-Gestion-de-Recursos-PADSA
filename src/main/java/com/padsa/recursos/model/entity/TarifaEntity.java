package com.padsa.recursos.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Entidad Tarifa para gestión de tarifas de proyectos y empleados.
 * Hereda de BaseEntity: auditoría automática (createdAt, updatedAt, createdBy, updatedBy)
 * y soft delete (estatus).
 * 
 * Tabla: tarifas
 * Relaciones:
 * - ManyToOne con ProyectoEntity
 * - ManyToOne con EmpleadoEntity
 */
@Entity
@Table(name = "tarifas")
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "tar_id")),
    @AttributeOverride(name = "clave", column = @Column(name = "tar_clave", length = 50, unique = true, nullable = false)),
    @AttributeOverride(name = "estatus", column = @Column(name = "estatus", length = 1, nullable = false))
})
@Data
@EqualsAndHashCode(callSuper = true)
public class TarifaEntity extends BaseEntity {

    // ============ RELACIONES (EXISTENTES) ============

    /**
     * Proyecto asociado a la tarifa
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proyecto_id", nullable = false)
    private ProyectoEntity proyecto;

    /**
     * Empleado asociado a la tarifa
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empleado_id", nullable = false)
    private EmpleadoEntity empleado;

    // ============ CAMPOS DE TARIFA (EXISTENTES) ============

    /**
     * Tarifa por hora
     */
    @Column(name = "tarifa_hora", precision = 10, scale = 2)
    private BigDecimal tarifaHora;

    /**
     * Tarifa para alianza
     */
    @Column(name = "tarifa_alianza", precision = 10, scale = 2)
    private BigDecimal tarifaAlianza;

    /**
     * Tarifa Axity
     */
    @Column(name = "tarifa_axity", precision = 10, scale = 2)
    private BigDecimal tarifaAxity;

    /**
     * Nivel de descuento aplicable
     */
    @Column(name = "nivel_descuento", precision = 5, scale = 2)
    private BigDecimal nivelDescuento;

    // ============ NUEVOS CAMPOS ============

    /**
     * Equipo asignado de Alianza
     */
    @Column(name = "equipo_alianza", length = 100)
    private String equipoAlianza;

    /**
     * Fecha de asignación del equipo
     */
    @Column(name = "fecha_asignacion_equipo")
    private LocalDate fechaAsignacionEquipo;

    /**
     * Fecha de arrendamiento
     */
    @Column(name = "fecha_arrendamiento")
    private LocalDate fechaArrendamiento;

    /**
     * Monto estimado para cobro (primera estimación)
     */
    @Column(name = "monto_estimado_cobro", precision = 12, scale = 2)
    private BigDecimal montoEstimadoCobro;

    /**
     * Monto estimado para cobro (segunda estimación)
     */
    @Column(name = "monto_estimado_cobro_2", precision = 12, scale = 2)
    private BigDecimal montoEstimadoCobro2;

    /**
     * Monto estimado para cobro (tercera estimación)
     */
    @Column(name = "monto_estimado_cobro_3", precision = 12, scale = 2)
    private BigDecimal montoEstimadoCobro3;

    /**
     * Monto real a facturar
     */
    @Column(name = "monto_real_facturar", precision = 12, scale = 2)
    private BigDecimal montoRealFacturar;

    /**
     * Fecha de última modificación (nota: actualizAt de AuditableEntity)
     * Campo redundante para compatibilidad BD pero se controla por updatedAt
     */
    @Column(name = "fecha_ultima_modificacion")
    private LocalDate fechaUltimaModificacion;

    /**
     * Usuario que hizo la última modificación (nota: updatedBy de AuditableEntity)
     * Campo redundante para compatibilidad BD pero se controla por updatedBy
     */
    @Column(name = "usuario_modificacion", length = 50)
    private String usuarioModificacion;

}
