package com.padsa.recursos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * DTO para creación y actualización de Regímenes Fiscales.
 */
@Data
public class RegimenFiscalRequestDTO {

    @NotBlank
    @Size(max = 50)
    private String clave;

    @NotBlank
    @Size(max = 255)
    private String descripcion;

    @Pattern(regexp = "A|I", message = "El estatus debe ser A (Activo) o I (Inactivo)")
    private String estatus;
}
