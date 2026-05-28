-- Migración: Agregar módulo Payments
-- Fecha: 2026-05-27
-- Descripción: Se crea la tabla payments con control de empleado, proyecto, mes, año y status

CREATE TABLE payments (
    payment_id BIGSERIAL PRIMARY KEY,
    payment_clave VARCHAR(50) NOT NULL UNIQUE,
    empleado_id BIGINT NOT NULL,
    proyecto_id BIGINT NOT NULL,
    mes SMALLINT NOT NULL,
    anio SMALLINT NOT NULL,
    horas_trabajadas NUMERIC(10,2),
    tarifa_hora NUMERIC(10,2),
    descuento NUMERIC(12,2),
    monto_final NUMERIC(14,2),
    tarifa_aplicada VARCHAR(100),
    numero_factura VARCHAR(100),
    oc VARCHAR(100),
    va VARCHAR(100),
    status VARCHAR(20) NOT NULL DEFAULT 'POR_PAGAR',
    estatus VARCHAR(1) NOT NULL DEFAULT 'A',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(255),
    updated_by VARCHAR(255),
    UNIQUE (empleado_id, proyecto_id, mes, anio)
);

CREATE INDEX idx_payment_empleado ON payments(empleado_id);
CREATE INDEX idx_payment_proyecto ON payments(proyecto_id);
CREATE INDEX idx_payment_mes_anio ON payments(mes, anio);
CREATE INDEX idx_payment_status ON payments(status);

ALTER TABLE payments
    ADD CONSTRAINT fk_payment_empleado FOREIGN KEY (empleado_id) REFERENCES empleados(emp_id) ON DELETE CASCADE;

ALTER TABLE payments
    ADD CONSTRAINT fk_payment_proyecto FOREIGN KEY (proyecto_id) REFERENCES proyectos(pry_id) ON DELETE CASCADE;
