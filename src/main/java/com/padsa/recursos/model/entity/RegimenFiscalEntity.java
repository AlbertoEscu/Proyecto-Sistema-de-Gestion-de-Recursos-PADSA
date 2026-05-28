package com.padsa.recursos.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.MappedSuperclass;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "regimenes_fiscales", indexes = {
        @Index(name = "idx_regimen_fiscal_estatus", columnList = "estatus")
})
@AttributeOverrides({
        @AttributeOverride(name = "id", column = @Column(name = "regimen_fiscal_id")),
        @AttributeOverride(name = "clave", column = @Column(name = "regimen_fiscal_clave", length = 50, unique = true, nullable = false)),
        @AttributeOverride(name = "estatus", column = @Column(name = "estatus", length = 1, nullable = false))
})
@Data
@EqualsAndHashCode(callSuper = true)
public class RegimenFiscalEntity extends BaseEntity {

    @Column(name = "descripcion", length = 255, nullable = false)
    private String descripcion;
}
