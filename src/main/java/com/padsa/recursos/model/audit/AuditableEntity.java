package com.padsa.recursos.model.audit;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * Clase base para auditoría automática con Spring Data JPA Auditing.
 * 
 * Campos que se llenan automáticamente:
 * - createdAt: Se establece en la primera creación (INSERT)
 * - updatedAt: Se actualiza en cada modificación (INSERT y UPDATE)
 * - createdBy: Se establece con el usuario autenticado en la creación
 * - updatedBy: Se actualiza con el usuario autenticado en cada modificación
 * 
 * Requisitos:
 * 1. AuditingConfig debe tener @EnableJpaAuditing
 * 2. AuditorAware<String> debe estar registrado en el contexto
 * 3. El usuario debe estar en SecurityContext (JWT Filter)
 */
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Data
public abstract class AuditableEntity {

    /**
     * Fecha de creación. Inmutable después de la creación.
     * Se establece automáticamente por @CreatedDate.
     */
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Fecha de última modificación.
     * Se actualiza automáticamente por @LastModifiedDate.
     */
    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    /**
     * Usuario que creó el registro.
     * Se establece automáticamente por @CreatedBy y AuditorAware.
     */
    @CreatedBy
    @Column(name = "created_by", length = 50)
    private String createdBy;

    /**
     * Usuario que modificó el registro por última vez.
     * Se actualiza automáticamente por @LastModifiedBy y AuditorAware.
     */
    @LastModifiedBy
    @Column(name = "updated_by", length = 50)
    private String updatedBy;

}
