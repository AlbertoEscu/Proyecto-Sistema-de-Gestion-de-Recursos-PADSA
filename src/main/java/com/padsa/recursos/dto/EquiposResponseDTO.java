package com.padsa.recursos.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EquiposResponseDTO {

    private Long id;
    private String clave;
    private Long empleadoId;
    private String empleadoClave;
    private String empleadoNombre;
    private String usuarioWalmart;
    private String vigenciaUsuario;
    private String marca;
    private String modelo;
    private String numeroSerie;
    private String accesorios;
    private String estatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
