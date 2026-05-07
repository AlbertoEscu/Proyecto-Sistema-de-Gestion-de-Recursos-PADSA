package com.padsa.recursos.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponseDTO {

    private String nombre;

    private String token;

    private String rol;
}
