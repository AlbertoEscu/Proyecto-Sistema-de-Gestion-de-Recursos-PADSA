package com.padsa.recursos.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "lider_compania", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"empleado_id", "compania_id", "tipo_lider"})
})
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "lid_id")),
    @AttributeOverride(name = "clave", column = @Column(name = "lid_clave", length = 50, unique = true, nullable = false)),
    @AttributeOverride(name = "estatus", column = @Column(name = "estatus", length = 1, nullable = false))
})
@Data
@EqualsAndHashCode(callSuper = true)
public class LiderPorCompaniaEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empleado_id", nullable = false)
    private EmpleadoEntity empleado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "compania_id", nullable = false)
    private CompaniaEntity compania;

    @Column(name = "tipo_lider", length = 50, nullable = false)
    private String tipoLider;
}
