package com.padsa.recursos.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "proveedores")
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "pro_id")),
    @AttributeOverride(name = "clave", column = @Column(name = "pro_clave", length = 50, unique = true, nullable = false)),
    @AttributeOverride(name = "estatus", column = @Column(name = "estatus", length = 1, nullable = false))
})
@Data
@EqualsAndHashCode(callSuper = true)
public class ProveedorEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "compania_id", nullable = false)
    private CompaniaEntity compania;

    @Column(name = "nombre_completo", length = 150)
    private String nombreCompleto;

    @Column(name = "curp", length = 18, unique = true)
    private String curp;

    @Column(name = "rfc", length = 13, unique = true)
    private String rfc;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "direccion", length = 200)
    private String direccion;

    @Column(name = "tipo_recurso")
    private Boolean tipoRecurso;

    @Column(name = "nss", length = 20)
    private String nss;
}
