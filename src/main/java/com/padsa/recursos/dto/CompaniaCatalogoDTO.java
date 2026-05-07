package com.padsa.recursos.dto;

public class CompaniaCatalogoDTO {

    private Long id;
    private String clave;

    public CompaniaCatalogoDTO(Long id, String clave) {
        this.id = id;
        this.clave = clave;
    }

    public Long getId() {
        return id;
    }

    public String getClave() {
        return clave;
    }
}
