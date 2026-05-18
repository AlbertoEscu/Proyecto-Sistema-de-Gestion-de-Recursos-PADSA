package com.padsa.recursos.model.entity;

import com.padsa.recursos.model.entity.EmpleadoEntity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Entity
@Table(name = "equipos", indexes = {
    @Index(name = "idx_equipo_estatus", columnList = "estatus"),
    @Index(name = "idx_equipo_usuario_walmart", columnList = "usuario_walmart"),
    @Index(name = "idx_equipo_numero_serie", columnList = "numero_serie"),
    @Index(name = "idx_equipo_empleado", columnList = "empleado_id")
})
@AttributeOverrides({
    @AttributeOverride(name = "id", column = @Column(name = "equipo_id")),
    @AttributeOverride(name = "clave", column = @Column(name = "equipo_clave", length = 50, unique = true, nullable = false)),
    @AttributeOverride(name = "estatus", column = @Column(name = "estatus", length = 1, nullable = false))
})
@Data
@EqualsAndHashCode(callSuper = true)
public class EquiposEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empleado_id", nullable = false)
    private EmpleadoEntity empleado;

    @Column(name = "usuario_walmart", length = 100, nullable = false)
    private String usuarioWalmart;

    @Column(name = "vigencia_usuario", length = 100, nullable = false)
    private String vigenciaUsuario;

    @Column(name = "marca", length = 100, nullable = false)
    private String marca;

    @Column(name = "modelo", length = 100, nullable = false)
    private String modelo;

    @Column(name = "numero_serie", length = 100, nullable = false)
    private String numeroSerie;

    @Column(name = "accesorios", length = 500)
    private String accesorios;
}
