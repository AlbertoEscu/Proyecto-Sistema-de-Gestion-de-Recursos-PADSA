package com.padsa.recursos.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proyecto_id", nullable = false)
    private ProyectoEntity proyecto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empleado_id", nullable = false)
    private EmpleadoEntity empleado;

    @Column(name = "tarifa_hora", precision = 10, scale = 2)
    private BigDecimal tarifaHora;

    @Column(name = "tarifa_alianza", precision = 10, scale = 2)
    private BigDecimal tarifaAlianza;

    @Column(name = "tarifa_axity", precision = 10, scale = 2)
    private BigDecimal tarifaAxity;

    @Column(name = "nivel_descuento", precision = 5, scale = 2)
    private BigDecimal nivelDescuento;
}