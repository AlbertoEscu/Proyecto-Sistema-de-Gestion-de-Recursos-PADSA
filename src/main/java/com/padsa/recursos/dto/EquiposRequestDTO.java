package com.padsa.recursos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EquiposRequestDTO {

    @NotBlank(message = "La clave no puede estar vacía")
    @Size(max = 50, message = "La clave no puede exceder 50 caracteres")
    private String clave;

    @NotNull(message = "El ID del empleado es requerido")
    private Long empleadoId;

    @NotBlank(message = "El usuario Walmart no puede estar vacío")
    @Size(max = 100, message = "El usuario Walmart no puede exceder 100 caracteres")
    private String usuarioWalmart;

    @NotBlank(message = "La vigencia de usuario no puede estar vacía")
    @Size(max = 100, message = "La vigencia de usuario no puede exceder 100 caracteres")
    private String vigenciaUsuario;

    @NotBlank(message = "La marca no puede estar vacía")
    @Size(max = 100, message = "La marca no puede exceder 100 caracteres")
    private String marca;

    @NotBlank(message = "El modelo no puede estar vacío")
    @Size(max = 100, message = "El modelo no puede exceder 100 caracteres")
    private String modelo;

    @NotBlank(message = "El número de serie no puede estar vacío")
    @Size(max = 100, message = "El número de serie no puede exceder 100 caracteres")
    private String numeroSerie;

    @NotBlank(message = "Los accesorios no pueden estar vacíos")
    @Size(max = 500, message = "Los accesorios no pueden exceder 500 caracteres")
    private String accesorios;

    @NotBlank(message = "El estatus es requerido")
    @Pattern(regexp = "A|I", message = "El estatus debe ser 'A' (Activo) o 'I' (Inactivo)")
    private String estatus;
}
