-- Migración: Agregar catálogo de Servicios Profesionales
-- Fecha: 2026-05-27
-- Descripción: Se crea la tabla servicios_profesionales con relación a empleados y regímenes fiscales

CREATE TABLE servicios_profesionales (
    servicio_profesional_id BIGSERIAL PRIMARY KEY,
    servicio_profesional_clave VARCHAR(50) NOT NULL UNIQUE,
    empleado_id BIGINT NOT NULL,
    regimen_fiscal_id BIGINT NOT NULL,
    subtotal NUMERIC(14,2),
    iva_trasladado NUMERIC(14,2),
    iva_retenido NUMERIC(14,2),
    isr NUMERIC(14,2),
    total NUMERIC(14,2),
    estatus VARCHAR(1) NOT NULL DEFAULT 'A',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(255),
    updated_by VARCHAR(255)
);

CREATE INDEX idx_servicio_profesional_estatus ON servicios_profesionales(estatus);
CREATE INDEX idx_servicio_profesional_empleado ON servicios_profesionales(empleado_id);
CREATE INDEX idx_servicio_profesional_regimen_fiscal ON servicios_profesionales(regimen_fiscal_id);

ALTER TABLE servicios_profesionales
    ADD CONSTRAINT fk_servicio_profesional_empleado FOREIGN KEY (empleado_id) REFERENCES empleados(emp_id) ON DELETE CASCADE;

ALTER TABLE servicios_profesionales
    ADD CONSTRAINT fk_servicio_profesional_regimen_fiscal FOREIGN KEY (regimen_fiscal_id) REFERENCES regimenes_fiscales(regimen_fiscal_id) ON DELETE RESTRICT;
