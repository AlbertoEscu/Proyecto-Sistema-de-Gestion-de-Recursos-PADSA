package com.padsa.recursos.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Entity
@Table(name = "vales", indexes = {
    @Index(name = "idx_vale_estatus", columnList = "estatus"),
    @Index(name = "idx_vale_empleado", columnList = "empleado_id"),
    @Index(name = "idx_vale_lote", columnList = "lote")
})
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "vale_id")),
    @AttributeOverride(name = "clave", column = @Column(name = "vale_clave", length = 50, unique = true, nullable = false)),
    @AttributeOverride(name = "estatus", column = @Column(name = "estatus", length = 1, nullable = false))
})
@Data
@EqualsAndHashCode(callSuper = true)
public class ValesEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empleado_id", nullable = false)
    private EmpleadoEntity empleado;

    @Column(name = "lote", length = 50, nullable = false)
    private String lote;

    @Column(name = "numero_tarjeta", length = 20, nullable = false)
    private String numeroTarjeta;

    @Column(name = "fecha_entrega")
    private LocalDate fechaEntrega;
}
