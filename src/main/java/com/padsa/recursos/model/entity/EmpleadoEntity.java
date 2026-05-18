package com.padsa.recursos.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Entity
@Table(name = "empleados", indexes = {
    @Index(name = "idx_emp_estatus", columnList = "estatus"),
    @Index(name = "idx_emp_compania", columnList = "compania_id")
})
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "emp_id")),
    @AttributeOverride(name = "clave", column = @Column(name = "emp_clave", length = 50, unique = true, nullable = false)),
    @AttributeOverride(name = "estatus", column = @Column(name = "estatus", length = 1, nullable = false))
})
@Data
@EqualsAndHashCode(callSuper = true)
public class EmpleadoEntity extends BaseEntity {

    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "compania_id", nullable = false)
    private CompaniaEntity compania;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "perfil_id")
    private PerfilEntity perfil;

    @Column(name = "nombre_completo", length = 150, nullable = false)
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

    @Column(name = "tipo_recurso", length = 20)
    private String tipoRecurso;

    @Column(name = "nss", length = 20)
    private String nss;

    @Column(name = "fecha_alta")
    private LocalDate fechaAlta;

    @Column(name = "fecha_baja")
    private LocalDate fechaBaja;

    @Column(name = "banco", length = 100)
    private String banco;

    @Column(name = "clave_bancaria", length = 50, unique = true)
    private String claveBancaria;

    @Column(name = "salario_mensual", precision = 10, scale = 2)
    private java.math.BigDecimal salarioMensual;

    @Column(name = "salario_diario_integrado", precision = 10, scale = 2)
    private java.math.BigDecimal salarioDiarioIntegrado;
}
