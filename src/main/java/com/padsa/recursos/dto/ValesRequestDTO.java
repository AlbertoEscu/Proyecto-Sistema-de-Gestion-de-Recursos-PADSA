package com.padsa.recursos.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ValesRequestDTO {

    @NotBlank(message = "La clave no puede estar vacía")
    @Size(max = 50, message = "La clave no puede exceder 50 caracteres")
    private String clave;

    @NotNull(message = "El ID del empleado es requerido")
    private Long empleadoId;

    @NotBlank(message = "El lote no puede estar vacío")
    @Size(max = 50, message = "El lote no puede exceder 50 caracteres")
    private String lote;

    @NotBlank(message = "El número de tarjeta no puede estar vacío")
    @Size(max = 20, message = "El número de tarjeta no puede exceder 20 caracteres")
    private String numeroTarjeta;

    private LocalDate fechaEntrega;

    @NotBlank(message = "El estatus es requerido")
    @Pattern(regexp = "A|I", message = "El estatus debe ser 'A' (Activo) o 'I' (Inactivo)")
    private String estatus;
}
