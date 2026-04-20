package com.padsa.recursos.security;

import com.padsa.recursos.model.entity.UsuarioEntity;
import com.padsa.recursos.repository.UsuarioRepository;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AuditorAwareImpl implements AuditorAware<String> {

    private final UsuarioRepository usuarioRepository;

    public AuditorAwareImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public Optional<String> getCurrentAuditor() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {

            return Optional.of("SYSTEM");

        }

        String username = authentication.getName();

        if (username == null || username.isEmpty() || "anonymousUser".equals(username)) {

            return Optional.of("SYSTEM");

        }

        return usuarioRepository.findByUsername(username)

            .map(UsuarioEntity::getUsername)

            .or(() -> Optional.of(username));

    }

}