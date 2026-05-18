-- Migración: Agregar campos de contrato a clientes
-- Fecha: 2026-05-17
-- Descripción: Se agregan campos de contrato a la entidad clientes

ALTER TABLE clientes
    ADD COLUMN numero_contrato VARCHAR(50),
    ADD COLUMN vigencia_contrato VARCHAR(100),
    ADD COLUMN fecha_inicio_contrato DATE,
    ADD COLUMN fecha_fin_contrato DATE;

CREATE INDEX idx_cli_numero_contrato ON clientes(numero_contrato);
CREATE INDEX idx_cli_vigencia_contrato ON clientes(vigencia_contrato);
