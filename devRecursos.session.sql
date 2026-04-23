-- =========================
-- COMPANIAS
-- =========================
INSERT INTO companias (
    estatus,
    created_at,
    updated_at,
    rfc,
    com_clave,
    created_by,
    updated_by,
    nombre,
    direccion_fiscal
)
VALUES (
    'A',
    NOW(),
    NOW(),
    'AXI010101AAA',
    'AXITY',
    'system',
    'system',
    'Axity',
    'CDMX'
);

-- =========================
-- CLIENTES
-- =========================
INSERT INTO clientes (
    estatus,
    created_at,
    updated_at,
    rfc,
    telefono,
    cli_clave,
    created_by,
    updated_by,
    email,
    nombre,
    razon_social,
    domicilio_fiscal
)
VALUES (
    'A',
    NOW(),
    NOW(),
    'CLI010101AAA',
    '5555555555',
    'CLI_AXITY',
    'system',
    'system',
    'cliente@axity.com',
    'Cliente Axity',
    'Cliente Axity SA de CV',
    'CDMX'
);

-- =========================
-- PERFILES
-- =========================
INSERT INTO perfiles (
    estatus,
    created_at,
    updated_at,
    created_by,
    per_clave,
    updated_by,
    nombre,
    descripcion
)
VALUES (
    'A',
    NOW(),
    NOW(),
    'system',
    'CONSULTOR',
    'system',
    'Consultor',
    'Perfil base para consultores'
);

-- =========================
-- PROYECTOS
-- ⚠️ usa subquery para FK
-- =========================
INSERT INTO proyectos (
    estatus,
    fecha_fin,
    fecha_inicio,
    cliente_id,
    created_at,
    horas_estimadas,
    updated_at,
    created_by,
    jira_id,
    modalidad,
    pry_clave,
    updated_by,
    area_negocio,
    director,
    gerente,
    nombre
)
VALUES (
    'A',
    '2026-12-31',
    '2026-01-01',
    (SELECT cli_id FROM clientes WHERE cli_clave = 'CLI_AXITY'),
    NOW(),
    1000,
    NOW(),
    'system',
    'JIRA-001',
    'Remoto',
    'PRY_MAINFRAME',
    'system',
    'TI',
    'Director TI',
    'Gerente TI',
    'mainframe'
);

-- =========================
-- EMPLEADOS
-- =========================
INSERT INTO empleados (
    estatus,
    fecha_alta,
    fecha_baja,
    tipo_recurso,
    compania_id,
    created_at,
    perfil_id,
    updated_at,
    rfc,
    curp,
    nss,
    telefono,
    created_by,
    emp_clave,
    updated_by,
    email,
    nombre_completo,
    direccion
)
VALUES (
    'A',
    '2026-01-01',
    NULL,
    true,
    (SELECT com_id FROM companias WHERE com_clave = 'AXITY'),
    NOW(),
    (SELECT per_id FROM perfiles WHERE per_clave = 'CONSULTOR'),
    NOW(),
    'XAXX010101000',
    'XAXX010101HDFXXX00',
    '12345678901',
    '5555555555',
    'system',
    'AITISA-EUFJ-0047',
    'system',
    'juan.escudero@axity.com',
    'Juan Alberto Escudero Flores',
    'CDMX'
);

-- =========================
-- EMPLEADO_PROYECTO
-- =========================
INSERT INTO empleado_proyecto (
    estatus,
    created_at,
    empleado_id,
    proyecto_id,
    updated_at,
    created_by,
    ep_clave,
    updated_by
)
VALUES (
    'A',
    NOW(),
    (SELECT emp_id FROM empleados WHERE emp_clave = 'AITISA-EUFJ-0047'),
    (SELECT pry_id FROM proyectos WHERE pry_clave = 'PRY_MAINFRAME'),
    NOW(),
    'system',
    'EP-001',
    'system'
);

-- =========================
-- TARIFAS
-- =========================
INSERT INTO tarifas (
    estatus,
    fecha_arrendamiento,
    fecha_asignacion_equipo,
    fecha_ultima_modificacion,
    monto_estimado_cobro,
    monto_estimado_cobro_2,
    monto_estimado_cobro_3,
    monto_real_facturar,
    nivel_descuento,
    tarifa_alianza,
    tarifa_axity,
    tarifa_hora,
    created_at,
    empleado_id,
    proyecto_id,
    updated_at,
    created_by,
    tar_clave,
    updated_by,
    usuario_modificacion,
    equipo_alianza
)
VALUES (
    'A',
    '2026-01-15',
    '2026-01-10',
    CURRENT_DATE,
    50000.00,
    52000.00,
    55000.00,
    53000.00,
    10.00,
    800.00,
    950.00,
    1000.00,
    NOW(),
    (SELECT emp_id FROM empleados WHERE emp_clave = 'AITISA-EUFJ-0047'),
    (SELECT pry_id FROM proyectos WHERE pry_clave = 'PRY_MAINFRAME'),
    NOW(),
    'system',
    'TAR-AXITY-001',
    'system',
    'system',
    'Equipo Alpha'
);