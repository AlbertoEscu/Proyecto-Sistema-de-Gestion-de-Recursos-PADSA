package com.padsa.recursos.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Entity
@Table(name = "pagos", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"empleado_id", "proyecto_id", "mes", "anio"})
}, indexes = {
    @Index(name = "idx_pag_empleado", columnList = "empleado_id"),
    @Index(name = "idx_pag_proyecto", columnList = "proyecto_id")
})
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "pag_id")),
    @AttributeOverride(name = "clave", column = @Column(name = "pag_clave", length = 50, unique = true, nullable = false)),
    @AttributeOverride(name = "estatus", column = @Column(name = "estatus", length = 1, nullable = false))
})
@Data
@EqualsAndHashCode(callSuper = true)
public class PagoEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empleado_id", nullable = false)
    private EmpleadoEntity empleado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proyecto_id", nullable = false)
    private ProyectoEntity proyecto;

    @Column(name = "mes")
    private Short mes;

    @Column(name = "anio")
    private Short anio;

    @Column(name = "total_horas", precision = 10, scale = 2)
    private BigDecimal totalHoras;

    @Column(name = "tarifa_hora", precision = 10, scale = 2)
    private BigDecimal tarifaHora;

    @Column(name = "monto_total", precision = 12, scale = 2)
    private BigDecimal montoTotal;
}
