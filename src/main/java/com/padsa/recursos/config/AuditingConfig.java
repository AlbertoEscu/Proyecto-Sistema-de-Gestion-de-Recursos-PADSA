package com.padsa.recursos.config;

import com.padsa.recursos.security.AuditorAwareImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Configuración de Spring Data JPA Auditing.
 * 
 * Esta configuración habilita la auditoría automática en todas las entidades
 * que extiendan de AuditableEntity o usen @CreatedDate, @LastModifiedDate,
 * @CreatedBy, @LastModifiedBy.
 * 
 * Funcionalidad:
 * - @CreatedDate: Automáticamente establece el timestamp de creación
 * - @LastModifiedDate: Automáticamente actualiza el timestamp de última modificación
 * - @CreatedBy: Automáticamente establece el usuario que creó el registro (via AuditorAware)
 * - @LastModifiedBy: Automáticamente actualiza el usuario que modificó el registro (via AuditorAware)
 * 
 * El usuario se obtiene del AuditorAware, que a su vez lo obtiene del SecurityContext.
 * Si no hay usuario autenticado, usa "SYSTEM" como auditor.
 * 
 * Ejemplo de flujo:
 * 1. Usuario hace login → JWT Token
 * 2. Frontend envía JWT en Authorization header
 * 3. JwtAuthFilter valida el JWT y pone username en SecurityContext
 * 4. Usuario crea/actualiza un registro
 * 5. Spring Data JPA Auditing llama a AuditorAware.getCurrentAuditor()
 * 6. AuditorAwareImpl obtiene username del SecurityContext
 * 7. Spring llena createdBy/updatedBy automáticamente
 */
@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorAware")
public class AuditingConfig {

    /**
     * Bean que proporciona el auditor (usuario actual) al sistema de auditoría.
     * 
     * @param auditorAwareImpl Implementación que obtiene el usuario del SecurityContext
     * @return AuditorAware<String> que retorna el username actual
     */
    @Bean(name = "auditorAware")
    public AuditorAware<String> auditorAware(AuditorAwareImpl auditorAwareImpl) {
        return auditorAwareImpl;
    }

}
