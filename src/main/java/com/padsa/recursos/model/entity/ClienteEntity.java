package com.padsa.recursos.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "clientes", indexes = {
    @Index(name = "idx_cli_estatus", columnList = "estatus")
})
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "cli_id")),
    @AttributeOverride(name = "clave", column = @Column(name = "cli_clave", length = 50, unique = true, nullable = false)),
    @AttributeOverride(name = "estatus", column = @Column(name = "estatus", length = 1, nullable = false))
})
@Data
@EqualsAndHashCode(callSuper = true)
public class ClienteEntity extends BaseEntity {

    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;

    @Column(name = "razon_social", length = 150)
    private String razonSocial;

    @Column(name = "rfc", length = 13, unique = true)
    private String rfc;

    @Column(name = "domicilio_fiscal", length = 200)
    private String domicilioFiscal;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "telefono", length = 20)
    private String telefono;
}
