package com.padsa.recursos.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardKpisResponseDTO {

    private Long personal;
    private Long perfiles;
    private Long clientes;
    private Long proyectos;
    private Long companias;
    private Long tarifas;
    private Long equipos;
}

