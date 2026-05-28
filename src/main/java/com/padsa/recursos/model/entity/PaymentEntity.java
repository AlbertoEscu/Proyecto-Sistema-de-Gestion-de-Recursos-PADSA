package com.padsa.recursos.model.entity;

import com.padsa.recursos.model.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Entity
@Table(name = "payments",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"empleado_id", "proyecto_id", "mes", "anio"})
    },
    indexes = {
        @Index(name = "idx_payment_empleado", columnList = "empleado_id"),
        @Index(name = "idx_payment_proyecto", columnList = "proyecto_id"),
        @Index(name = "idx_payment_mes_anio", columnList = "mes, anio"),
        @Index(name = "idx_payment_status", columnList = "status")
    }
)
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "payment_id")),
    @AttributeOverride(name = "clave", column = @Column(name = "payment_clave", length = 50, unique = true, nullable = false)),
    @AttributeOverride(name = "estatus", column = @Column(name = "estatus", length = 1, nullable = false))
})
@Data
@EqualsAndHashCode(callSuper = true)
public class PaymentEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empleado_id", nullable = false)
    private EmpleadoEntity empleado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proyecto_id", nullable = false)
    private ProyectoEntity proyecto;

    @Column(name = "mes", nullable = false)
    private Short mes;

    @Column(name = "anio", nullable = false)
    private Short anio;

    @Column(name = "horas_trabajadas", precision = 10, scale = 2)
    private BigDecimal horasTrabajadas;

    @Column(name = "tarifa_hora", precision = 10, scale = 2)
    private BigDecimal tarifaHora;

    @Column(name = "descuento", precision = 12, scale = 2)
    private BigDecimal descuento;

    @Column(name = "monto_final", precision = 14, scale = 2)
    private BigDecimal montoFinal;

    @Column(name = "tarifa_aplicada", length = 100)
    private String tarifaAplicada;

    @Column(name = "numero_factura", length = 100)
    private String numeroFactura;

    @Column(name = "oc", length = 100)
    private String oc;

    @Column(name = "va", length = 100)
    private String va;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20, nullable = false)
    private PaymentStatus status;
}
