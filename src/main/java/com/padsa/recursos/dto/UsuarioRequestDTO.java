package com.padsa.recursos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de solicitud para crear o actualizar usuarios
 * No incluye campos de auditoría
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioRequestDTO {

    @NotBlank
    @Size(max = 50)
    private String clave;

    @NotBlank
    @Size(max = 50)
    private String username;

    @NotBlank
    @Size(min = 4, max = 255)
    private String password;

    @NotBlank
    @Size(max = 150)
    private String nombre;

    @Size(max = 20)
    private String rol = "USER";

    @NotBlank
    @Pattern(regexp = "A|I", message = "El estatus debe ser 'A' o 'I'")
    private String estatus;
}

