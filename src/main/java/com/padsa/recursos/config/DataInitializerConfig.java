package com.padsa.recursos.config;

import com.padsa.recursos.model.entity.UsuarioEntity;
import com.padsa.recursos.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@Slf4j
@RequiredArgsConstructor
public class DataInitializerConfig {

    private final PasswordEncoder passwordEncoder;

    @Bean
public CommandLineRunner initializeData(UsuarioRepository usuarioRepository) {

    return args -> {

        // 🔹 ADMIN
        if (!usuarioRepository.existsByUsername("admin")) {

            UsuarioEntity admin = new UsuarioEntity();
            admin.setClave("admin-001");
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("1234"));
            admin.setNombre("Administrador");
            admin.setRol("ADMIN");
            admin.setEstatus("A");

            usuarioRepository.save(admin);

            log.info("✅ Usuario ADMIN creado");

        } else {
            log.info("ℹ️ Usuario admin ya existe");
        }


        // 🔹 USER
        if (!usuarioRepository.existsByUsername("user")) {

            UsuarioEntity user = new UsuarioEntity();
            user.setClave("user-001");
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("1234"));
            user.setNombre("Usuario General");
            user.setRol("USER");
            user.setEstatus("A");

            usuarioRepository.save(user);

            log.info("✅ Usuario USER creado");

        } else {
            log.info("ℹ️ Usuario user ya existe");
        }

    };
}

}
