package com.padsa.recursos.config;

import com.padsa.recursos.security.AuditorAwareImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorAware")
public class AuditingConfig {

    @Bean(name = "auditorAware")
    public AuditorAware<String> auditorAware(AuditorAwareImpl auditorAwareImpl) {
        return auditorAwareImpl;
    }

}