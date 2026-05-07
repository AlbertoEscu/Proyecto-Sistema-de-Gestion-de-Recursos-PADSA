package com.padsa.recursos.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(
    name = "horas_trabajadas",
    indexes = {
        @Index(name = "idx_hor_empleado", columnList = "empleado_id"),
        @Index(name = "idx_hor_proyecto", columnList = "proyecto_id"),
        @Index(name = "idx_hor_mes_anio", columnList = "mes, anio")
    }
)
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "hor_id")),
    @AttributeOverride(name = "clave", column = @Column(name = "hor_clave", length = 50, unique = true, nullable = false)),
    @AttributeOverride(name = "estatus", column = @Column(name = "estatus", length = 1, nullable = false))
})
@Data
@EqualsAndHashCode(callSuper = true)
public class HorasTrabajadasEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empleado_id", nullable = false)
    private EmpleadoEntity empleado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proyecto_id", nullable = false)
    private ProyectoEntity proyecto;

    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;

    @Column(name = "mes", nullable = false)
    private Short mes;

    @Column(name = "anio", nullable = false)
    private Short anio;

    @Column(name = "horas", precision = 10, scale = 2, nullable = false)
    private BigDecimal horas;

    @Column(name = "descripcion", length = 200)
    private String descripcion;
}
