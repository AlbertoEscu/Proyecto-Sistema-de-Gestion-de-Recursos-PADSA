package com.padsa.recursos.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * Entidad Usuario con auditoría JPA integrada.
 * Extiende BaseEntity para herdar campos de auditoría automática.
 * Tabla: usuarios
 */
@Entity
@Table(name = "usuarios", uniqueConstraints = {
    @UniqueConstraint(columnNames = "username", name = "uk_usuarios_username")
})
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "usr_id")),
    @AttributeOverride(name = "clave", column = @Column(name = "usr_clave", length = 50, unique = true, nullable = false)),
    @AttributeOverride(name = "estatus", column = @Column(name = "estatus", length = 1, nullable = false))
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UsuarioEntity extends BaseEntity {

    /**
     * Username único para login
     */
    @Column(name = "username", length = 50, unique = true, nullable = false)
    private String username;

    /**
     * Password encriptado con BCrypt
     */
    @Column(name = "password", nullable = false, length = 255)
    private String password;

    /**
     * Nombre completo del usuario
     */
    @Column(name = "nombre", length = 150)
    private String nombre;

    /**
     * Rol del usuario: ADMIN, USER
     */
    @Column(name = "rol", length = 20, nullable = false)
    private String rol = "USER";
}
