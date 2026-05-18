package com.padsa.recursos.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class EmpleadoResponseDTO {

    private Long id;
    private String clave;
    private Long companiaId;
    private String companiaClave;
    private Long perfilId;
    private String perfilClave;
    private String nombreCompleto;
    private String curp;
    private String rfc;
    private String telefono;
    private String email;
    private String direccion;
    private String tipoRecurso;
    private String nss;
    private LocalDate fechaAlta;
    private LocalDate fechaBaja;
    private String banco;
    private String claveBancaria;
    private BigDecimal salarioMensual;
    private BigDecimal salarioDiarioIntegrado;
    private String numeroTarjeta;
    private String estatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
