-- Migración: Crear módulo Equipos (Computadoras)
-- Fecha: 2026-05-18
-- Descripción: Se crea la tabla equipos con su estructura y estatus para soft delete

CREATE TABLE equipos (
    equipo_id BIGSERIAL PRIMARY KEY,
    equipo_clave VARCHAR(50) NOT NULL UNIQUE,
    usuario_walmart VARCHAR(100) NOT NULL,
    vigencia_usuario VARCHAR(100) NOT NULL,
    marca VARCHAR(100) NOT NULL,
    modelo VARCHAR(100) NOT NULL,
    numero_serie VARCHAR(100) NOT NULL,
    empleado_id BIGINT NOT NULL,
    accesorios VARCHAR(500),
    estatus VARCHAR(1) NOT NULL DEFAULT 'A',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(255),
    updated_by VARCHAR(255)
);

CREATE INDEX idx_equipo_estatus ON equipos(estatus);
CREATE INDEX idx_equipo_usuario_walmart ON equipos(usuario_walmart);
CREATE INDEX idx_equipo_numero_serie ON equipos(numero_serie);
CREATE INDEX idx_equipo_empleado ON equipos(empleado_id);

ALTER TABLE equipos
    ADD CONSTRAINT fk_equipo_empleado FOREIGN KEY (empleado_id) REFERENCES empleados(emp_id) ON DELETE CASCADE;
