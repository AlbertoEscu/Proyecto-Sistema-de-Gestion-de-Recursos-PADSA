package com.padsa.recursos.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "companias")
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "com_id")),
    @AttributeOverride(name = "clave", column = @Column(name = "com_clave", length = 50, unique = true, nullable = false)),
    @AttributeOverride(name = "estatus", column = @Column(name = "estatus", length = 1, nullable = false))
})
@Data
@EqualsAndHashCode(callSuper = true)
public class CompaniaEntity extends BaseEntity {

    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;

    @Column(name = "rfc", length = 13, unique = true)
    private String rfc;

    @Column(name = "direccion_fiscal", length = 200)
    private String direccionFiscal;
}
