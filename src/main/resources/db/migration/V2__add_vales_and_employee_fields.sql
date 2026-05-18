-- Migración: Agregar campos a empleados y crear tabla vales
-- Fecha: 2026-05-17
-- Descripción: Se agregan campos bancarios a empleados y se crea la nueva tabla vales

-- =====================================================
-- 1. ALTER TABLE empleados - Agregar campos bancarios
-- =====================================================

ALTER TABLE empleados ADD COLUMN banco VARCHAR(100);
ALTER TABLE empleados ADD COLUMN clave_bancaria VARCHAR(50) UNIQUE;
ALTER TABLE empleados ADD COLUMN salario_mensual DECIMAL(10, 2);
ALTER TABLE empleados ADD COLUMN salario_diario_integrado DECIMAL(10, 2);

-- =====================================================
-- 2. CREATE TABLE vales
-- =====================================================

CREATE TABLE vales (
    vale_id BIGSERIAL PRIMARY KEY,
    vale_clave VARCHAR(50) NOT NULL UNIQUE,
    empleado_id BIGINT NOT NULL,
    lote VARCHAR(50) NOT NULL,
    numero_tarjeta VARCHAR(20) NOT NULL,
    fecha_entrega DATE,
    estatus VARCHAR(1) NOT NULL DEFAULT 'A',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(255),
    updated_by VARCHAR(255),
    CONSTRAINT fk_vale_empleado FOREIGN KEY (empleado_id) REFERENCES empleados(emp_id) ON DELETE CASCADE
);

-- =====================================================
-- 3. CREATE INDEXES
-- =====================================================

CREATE INDEX idx_vale_estatus ON vales(estatus);
CREATE INDEX idx_vale_empleado ON vales(empleado_id);
CREATE INDEX idx_vale_lote ON vales(lote);

-- =====================================================
-- Fin de migración
-- =====================================================
