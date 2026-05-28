INSERT INTO companias (
    estatus,
    com_id,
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
    1,
    NOW(),
    NOW(),
    'AXI010101AAA',
    'AXITY',
    'system',
    'system',
    'Axity',
    'CDMX'
);

INSERT INTO clientes (
    estatus,
    cli_id,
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
    1,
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

INSERT INTO proyectos (
    estatus,
    fecha_fin,
    fecha_inicio,
    cliente_id,
    created_at,
    horas_estimadas,
    pry_id,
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
    1,
    NOW(),
    1000,
    1,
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

INSERT INTO perfiles (
    estatus,
    created_at,
    per_id,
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
    1,
    NOW(),
    'system',
    'CONSULTOR',
    'system',
    'Consultor',
    'Perfil base para consultores'
);

INSERT INTO empleados (
    estatus,
    fecha_alta,
    fecha_baja,
    tipo_recurso,
    compania_id,
    created_at,
    emp_id,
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
    1,
    NOW(),
    100,
    1,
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
)
ON CONFLICT (emp_id) DO NOTHING;

INSERT INTO empleado_proyecto (
    estatus,
    created_at,
    empleado_id,
    ep_id,
    proyecto_id,
    updated_at,
    created_by,
    ep_clave,
    updated_by
)
VALUES (
    'A',
    NOW(),
    100,
    1,
    1,
    NOW(),
    'system',
    'EP-001',
    'system'
)
ON CONFLICT (ep_id) DO NOTHING;

INSERT INTO regimenes_fiscales (
    estatus,
    created_at,
    regimen_fiscal_id,
    updated_at,
    created_by,
    regimen_fiscal_clave,
    updated_by,
    descripcion
)
VALUES (
    'A',
    CURRENT_TIMESTAMP,
    1,
    CURRENT_TIMESTAMP,
    'admin',
    'HONORARIOS',
    'admin',
    'Servicios Profesionales / Honorarios'
);

INSERT INTO regimenes_fiscales (
    estatus,
    created_at,
    regimen_fiscal_id,
    updated_at,
    created_by,
    regimen_fiscal_clave,
    updated_by,
    descripcion
)
VALUES (
    'A',
    CURRENT_TIMESTAMP,
    2,
    CURRENT_TIMESTAMP,
    'admin',
    'RESICO',
    'admin',
    'Régimen Simplificado de Confianza'
);