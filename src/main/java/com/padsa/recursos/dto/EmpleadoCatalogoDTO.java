package com.padsa.recursos.dto;

public class EmpleadoCatalogoDTO {

    private Long id;
    private String claveEmpleado;
    private String nombreCompleto;

    public EmpleadoCatalogoDTO(Long id, String claveEmpleado, String nombreCompleto) {
        this.id = id;
        this.claveEmpleado = claveEmpleado;
        this.nombreCompleto = nombreCompleto;
    }

    public Long getId() {
        return id;
    }

    public String getClaveEmpleado() {
        return claveEmpleado;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }
}
