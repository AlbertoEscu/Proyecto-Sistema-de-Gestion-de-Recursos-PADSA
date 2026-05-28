package com.padsa.recursos.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Entity
@Table(name = "servicios_profesionales")
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "servicio_profesional_id")),
    @AttributeOverride(name = "clave", column = @Column(name = "servicio_profesional_clave", length = 50, unique = true, nullable = false)),
    @AttributeOverride(name = "estatus", column = @Column(name = "estatus", length = 1, nullable = false))
})
@Data
@EqualsAndHashCode(callSuper = true)
public class ServicioProfesionalEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empleado_id", nullable = false)
    private EmpleadoEntity empleado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "regimen_fiscal_id", nullable = false)
    private RegimenFiscalEntity regimenFiscal;

    @Column(name = "subtotal", precision = 14, scale = 2)
    private BigDecimal subtotal;

    @Column(name = "iva_trasladado", precision = 14, scale = 2)
    private BigDecimal ivaTrasladado;

    @Column(name = "iva_retenido", precision = 14, scale = 2)
    private BigDecimal ivaRetenido;

    @Column(name = "isr", precision = 14, scale = 2)
    private BigDecimal isr;

    @Column(name = "total", precision = 14, scale = 2)
    private BigDecimal total;
}
