package com.padsa.recursos.service.impl;

import com.padsa.recursos.dto.LoginRequestDTO;
import com.padsa.recursos.dto.LoginResponseDTO;
import com.padsa.recursos.exception.BadRequestException;
import com.padsa.recursos.model.entity.UsuarioEntity;
import com.padsa.recursos.repository.UsuarioRepository;
import com.padsa.recursos.security.JwtUtil;
import com.padsa.recursos.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UsuarioRepository usuarioRepository;

    private final JwtUtil jwtUtil;

    private final PasswordEncoder passwordEncoder;

    @Override
    public LoginResponseDTO login(LoginRequestDTO request) {

        UsuarioEntity usuario = usuarioRepository.findByUsername(request.getUsername())

            .orElseThrow(() -> new BadRequestException("Usuario no encontrado"));

        if (!passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {

            throw new BadRequestException("Contraseña incorrecta");

        }

        String token = jwtUtil.generarToken(usuario.getUsername(), usuario.getRol());

        return new LoginResponseDTO(usuario.getNombre(), token, usuario.getRol());

    }

}


