package com.padsa.recursos.dto;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class EmpleadoRequestDTO {

    @NotBlank
    @Size(max = 50)
    private String clave;

    @NotNull
    private Long companiaId;

    private Long perfilId;

    @NotBlank
    @Size(max = 150)
    private String nombreCompleto;

    @Size(max = 18)
    private String curp;

    @Size(max = 13)
    private String rfc;

    @Size(max = 20)
    private String telefono;

    @Size(max = 100)
    private String email;

    @Size(max = 200)
    private String direccion;

    @Pattern(regexp = "^(Administrativo|Tecnico)$", message = "tipoRecurso debe ser 'Administrativo' o 'Tecnico'")
    private String tipoRecurso;

    @Size(max = 20)
    private String nss;

    private LocalDate fechaAlta;

    private LocalDate fechaBaja;

    @Size(max = 100)
    private String banco;

    @Size(max = 50)
    private String claveBancaria;

    private BigDecimal salarioMensual;

    private BigDecimal salarioDiarioIntegrado;

    @NotBlank
    @Pattern(regexp = "A|I", message = "El estatus debe ser 'A' o 'I'")
    private String estatus;
}
