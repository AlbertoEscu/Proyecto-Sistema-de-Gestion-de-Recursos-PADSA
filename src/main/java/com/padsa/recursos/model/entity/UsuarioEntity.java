package com.padsa.recursos.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "usuarios", uniqueConstraints = {
    @UniqueConstraint(columnNames = "username")
})
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "usr_id")),
    @AttributeOverride(name = "clave", column = @Column(name = "usr_clave", length = 50, unique = true, nullable = false)),
    @AttributeOverride(name = "estatus", column = @Column(name = "estatus", length = 1, nullable = false))
})
@Data
@EqualsAndHashCode(callSuper = true)
public class UsuarioEntity extends BaseEntity {

    @Column(name = "username", length = 50, unique = true, nullable = false)
    private String username;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "nombre", length = 150)
    private String nombre;

    @Column(name = "rol", length = 20, nullable = false)
    private String rol = "USER";
}