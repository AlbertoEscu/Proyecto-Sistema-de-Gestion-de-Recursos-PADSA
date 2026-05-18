-- Script de ejemplo: Insertar datos en tabla vales
-- Nota: Ejecutar solo después de que existan empleados en la base de datos

-- Ejemplo 1: Vale para el primer empleado
INSERT INTO vales (
    vale_clave, empleado_id, lote, numero_tarjeta, fecha_entrega, estatus,
    created_at, updated_at, created_by, updated_by
) VALUES (
    'VALE-001-2026',
    (SELECT emp_id FROM empleados WHERE emp_clave = 'EMP001' LIMIT 1),
    'LOTE-001',
    '4111111111111111',
    NOW()::DATE,
    'A',
    NOW(), NOW(),
    'system', 'system'
) ON CONFLICT DO NOTHING;

-- Ejemplo 2: Vale para el segundo empleado (si existe)
INSERT INTO vales (
    vale_clave, empleado_id, lote, numero_tarjeta, fecha_entrega, estatus,
    created_at, updated_at, created_by, updated_by
) VALUES (
    'VALE-002-2026',
    (SELECT emp_id FROM empleados WHERE emp_clave = 'EMP002' LIMIT 1),
    'LOTE-001',
    '4222222222222222',
    NOW()::DATE,
    'A',
    NOW(), NOW(),
    'system', 'system'
) ON CONFLICT DO NOTHING;

-- Ejemplo 3: Vale inactivo para pruebas de soft delete
INSERT INTO vales (
    vale_clave, empleado_id, lote, numero_tarjeta, fecha_entrega, estatus,
    created_at, updated_at, created_by, updated_by
) VALUES (
    'VALE-003-2026',
    (SELECT emp_id FROM empleados WHERE emp_clave = 'EMP001' LIMIT 1),
    'LOTE-002',
    '4333333333333333',
    NOW()::DATE,
    'I',
    NOW(), NOW(),
    'system', 'system'
) ON CONFLICT DO NOTHING;

-- Actualizar datos bancarios de empleados (ejemplo)
UPDATE empleados
SET
    banco = 'Banco XYZ',
    clave_bancaria = 'BXY-EMP001',
    salario_mensual = 15000.00,
    salario_diario_integrado = 500.00
WHERE emp_clave = 'EMP001';

UPDATE empleados
SET
    banco = 'Banco ABC',
    clave_bancaria = 'ABC-EMP002',
    salario_mensual = 20000.00,
    salario_diario_integrado = 666.67
WHERE emp_clave = 'EMP002';
