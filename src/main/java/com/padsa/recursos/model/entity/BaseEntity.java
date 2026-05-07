package com.padsa.recursos.model.entity;

import com.padsa.recursos.model.audit.AuditableEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@MappedSuperclass
@Data
@EqualsAndHashCode(callSuper = true)
public abstract class BaseEntity extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50, unique = true, nullable = false)
    private String clave;

    @Column(length = 1, nullable = false)
    private String estatus = "A"; // A=Activo, I=Inactivo, P=Pendiente
}
