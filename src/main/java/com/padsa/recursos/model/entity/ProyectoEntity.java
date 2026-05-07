package com.padsa.recursos.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Entity
@Table(name = "proyectos", indexes = {
    @Index(name = "idx_pry_cliente", columnList = "cliente_id")
})
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "pry_id")),
    @AttributeOverride(name = "clave", column = @Column(name = "pry_clave", length = 50, unique = true, nullable = false)),
    @AttributeOverride(name = "estatus", column = @Column(name = "estatus", length = 1, nullable = false))
})
@Data
@EqualsAndHashCode(callSuper = true)
public class ProyectoEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private ClienteEntity cliente;

    @Column(name = "nombre", length = 150, nullable = false)
    private String nombre;

    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    @Column(name = "jira_id", length = 50, unique = true)
    private String jiraId;

    @Column(name = "modalidad", length = 50)
    private String modalidad;

    @Column(name = "director", length = 100)
    private String director;

    @Column(name = "gerente", length = 100)
    private String gerente;

    @Column(name = "area_negocio", length = 100)
    private String areaNegocio;

    @Column(name = "horas_estimadas")
    private Long horasEstimadas;
}
