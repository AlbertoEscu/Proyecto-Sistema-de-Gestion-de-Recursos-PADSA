package com.padsa.recursos.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ClienteResponseDTO {

    private Long id;
    private String clave;
    private String nombre;
    private String razonSocial;
    private String rfc;
    private String domicilioFiscal;
    private String email;
    private String telefono;
    private String numeroContrato;
    private String vigenciaContrato;
    private LocalDate fechaInicioContrato;
    private LocalDate fechaFinContrato;
    private String estatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
