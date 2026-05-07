package com.padsa.recursos.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Implementación de AuditorAware para Spring Data JPA Auditing.
 * Obtiene el usuario autenticado desde el SecurityContext (JWT) y lo proporciona
 * automáticamente para los campos @CreatedBy y @LastModifiedBy.
 * 
 * Flujo:
 * 1. JwtAuthFilter extrae el username del JWT y lo pone en Authentication.getName()
 * 2. Cuando se guarda una entidad, Spring Data JPA Auditing llama a getCurrentAuditor()
 * 3. Retornamos el username, que se guarda automáticamente en createdBy/updatedBy
 */
@Component
@Slf4j
public class AuditorAwareImpl implements AuditorAware<String> {

    /**
     * Obtiene el usuario autenticado actual del SecurityContext.
     * 
     * @return Optional con el username, o "SYSTEM" si no hay autenticación
     */
    @Override
    public Optional<String> getCurrentAuditor() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

            // Validar que haya autenticación
            if (authentication == null || !authentication.isAuthenticated()) {
                log.debug("No hay autenticación activa, usando auditor: SYSTEM");
                return Optional.of("SYSTEM");
            }

            String username = authentication.getName();

            // Validar que el username sea válido
            if (username == null || username.isEmpty() || "anonymousUser".equals(username)) {
                log.debug("Usuario anónimo detectado, usando auditor: SYSTEM");
                return Optional.of("SYSTEM");
            }

            log.debug("Auditor detectado: {}", username);
            return Optional.of(username);

        } catch (Exception ex) {
            log.error("Error al obtener auditor del SecurityContext", ex);
            return Optional.of("SYSTEM");
        }
    }

}
