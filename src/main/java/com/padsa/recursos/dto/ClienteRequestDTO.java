package com.padsa.recursos.dto;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

@Data
public class ClienteRequestDTO {

    @NotBlank
    @Size(max = 50)
    private String clave;

    @NotBlank
    @Size(max = 100)
    private String nombre;

    @Size(max = 150)
    private String razonSocial;

    @Size(max = 13)
    private String rfc;

    @Size(max = 200)
    private String domicilioFiscal;

    @Size(max = 100)
    private String email;

    @Size(max = 20)
    private String telefono;

    @Size(max = 50)
    private String numeroContrato;

    @Size(max = 100)
    private String vigenciaContrato;

    private LocalDate fechaInicioContrato;

    private LocalDate fechaFinContrato;

    @NotBlank
    @Pattern(regexp = "A|I", message = "El estatus debe ser 'A' o 'I'")
    private String estatus;
}

