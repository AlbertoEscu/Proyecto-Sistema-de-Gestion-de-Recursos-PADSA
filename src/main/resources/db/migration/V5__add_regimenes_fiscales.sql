-- Migración: Agregar catálogo de Regímenes Fiscales
-- Fecha: 2026-05-27
-- Descripción: Se crea la tabla regimenes_fiscales para el catálogo de regímenes fiscales de México

CREATE TABLE regimenes_fiscales (
    regimen_fiscal_id BIGSERIAL PRIMARY KEY,
    regimen_fiscal_clave VARCHAR(50) NOT NULL UNIQUE,
    descripcion VARCHAR(255) NOT NULL,
    estatus VARCHAR(1) NOT NULL DEFAULT 'A',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(255),
    updated_by VARCHAR(255)
);

CREATE INDEX idx_regimen_fiscal_estatus ON regimenes_fiscales(estatus);
