package com.padsa.recursos.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "empleado_proyecto", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"empleado_id", "proyecto_id"})
})
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "ep_id")),
    @AttributeOverride(name = "clave", column = @Column(name = "ep_clave", length = 50, unique = true, nullable = false)),
    @AttributeOverride(name = "estatus", column = @Column(name = "estatus", length = 1, nullable = false))
})
@Data
@EqualsAndHashCode(callSuper = true)
public class EmpleadoProyectoEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empleado_id", nullable = false)
    private EmpleadoEntity empleado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proyecto_id", nullable = false)
    private ProyectoEntity proyecto;
}
