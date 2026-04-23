# 📋 Entidades y Relaciones del Sistema PADSA

**Última actualización:** 21 de Abril de 2026

## 📑 Índice de Contenidos
1. [Arquitectura General](#arquitectura-general)
2. [Clase Base](#clase-base)
3. [Entidades Principales](#entidades-principales)
4. [Relaciones y Dependencias](#relaciones-y-dependencias)
5. [Diagrama de Relaciones](#diagrama-de-relaciones)

---

## 🏗️ Arquitectura General

### Estructura de Herencia
```
┌─────────────────────────────────┐
│      AuditableEntity            │
│  (Base para auditoría JPA)      │
│  - createdAt: LocalDateTime     │
│  - updatedAt: LocalDateTime     │
│  - createdBy: String            │
│  - updatedBy: String            │
└────────────┬────────────────────┘
             │
             └──→ BaseEntity (MappedSuperclass)
                  - id: Long (PK)
                  - clave: String (unique, required)
                  - estatus: String (1 char: A/I/P)
                  
                  └──→ TODAS LAS ENTIDADES HEREDAN
```

### Campos Heredados en Cada Entidad
| Campo | Tipo | Descripción |
|-------|------|-------------|
| `id` | Long | Identificador único (Primary Key, auto-generado) |
| `clave` | String | Clave única para negocio (única, requerida, max 50 chars) |
| `estatus` | String | Estado: **A**=Activo, **I**=Inactivo, **P**=Pendiente |
| `createdAt` | LocalDateTime | Fecha de creación (auditoría) |
| `updatedAt` | LocalDateTime | Última actualización (auditoría) |
| `createdBy` | String | Usuario que creó (auditoría) |
| `updatedBy` | String | Usuario que actualizó (auditoría) |

---

## 🔷 Clase Base

### BaseEntity
**Ubicación:** `com.padsa.recursos.model.entity.BaseEntity`  
**Tipo:** MappedSuperclass (Abstract)  
**Hereda:** AuditableEntity

**Propósito:**
- Proporciona campos comunes a todas las entidades
- Implementa soft delete mediante `estatus`
- Proporciona campos de auditoría automática

**Configuración:**
```java
@MappedSuperclass
public abstract class BaseEntity extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(length = 50, unique = true, nullable = false)
    private String clave;
    
    @Column(length = 1, nullable = false)
    private String estatus = "A"; // A=Activo, I=Inactivo, P=Pendiente
}
```

---

## 📚 Entidades Principales

### 1. **CompaniaEntity**
**Tabla:** `companias` | **Prefijo:** `com_`

**Propósito:** Almacena información de las compañías del sistema.

**Campos:**
| Campo | Tipo | Restricciones | Descripción |
|-------|------|---------------|-------------|
| `nombre` | String(100) | NOT NULL | Nombre de la compañía |
| `rfc` | String(13) | UNIQUE | RFC de la compañía |
| `direccionFiscal` | String(200) | - | Dirección fiscal completa |

**Índices:** Ninguno configurado

**Relaciones:**
- ← **EmpleadoEntity** (1:N)
- ← **ProveedorEntity** (1:N)
- ← **LiderPorCompaniaEntity** (1:N)

**Ejemplo de uso:**
```java
CompaniaEntity compania = new CompaniaEntity();
compania.setNombre("PADSA");
compania.setRfc("PAD123456ABC");
compania.setDireccionFiscal("Calle Principal 123, CDMX");
compania.setClave("COMP_001");
compania.setEstatus("A");
```

---

### 2. **ClienteEntity**
**Tabla:** `clientes` | **Prefijo:** `cli_`

**Propósito:** Almacena información de los clientes de PADSA.

**Campos:**
| Campo | Tipo | Restricciones | Descripción |
|-------|------|---------------|-------------|
| `nombre` | String(100) | NOT NULL | Nombre del cliente |
| `razonSocial` | String(150) | - | Razón social del cliente |
| `rfc` | String(13) | UNIQUE | RFC del cliente |
| `domicilioFiscal` | String(200) | - | Domicilio fiscal |
| `email` | String(100) | - | Email de contacto |
| `telefono` | String(20) | - | Teléfono de contacto |

**Índices:**
- `idx_cli_estatus` en `estatus`

**Relaciones:**
- ← **ProyectoEntity** (1:N)

**Ejemplo de uso:**
```java
ClienteEntity cliente = new ClienteEntity();
cliente.setNombre("Empresa XYZ");
cliente.setRfc("EMP123456XYZ");
cliente.setEmail("contacto@empresa.com");
```

---

### 3. **UsuarioEntity**
**Tabla:** `usuarios` | **Prefijo:** `usr_`

**Propósito:** Almacena credenciales de acceso al sistema.

**Campos:**
| Campo | Tipo | Restricciones | Descripción |
|-------|------|---------------|-------------|
| `username` | String(50) | UNIQUE, NOT NULL | Usuario para login |
| `password` | String(255) | NOT NULL | Password encriptado (BCrypt) |
| `nombre` | String(150) | - | Nombre completo del usuario |
| `rol` | String(20) | NOT NULL | Rol: ADMIN, USER (default: USER) |

**Índices:**
- `uk_usuarios_username` (Unique en username)

**Relaciones:** Ninguna (tabla standalone)

**Nota:** No hereda explícitamente de BaseEntity en este documento, pero implementa auditoría.

---

### 4. **PerfilEntity**
**Tabla:** `perfiles` | **Prefijo:** `per_`

**Propósito:** Define perfiles/posiciones de empleados (Ingeniero, Manager, Consultor, etc.).

**Campos:**
| Campo | Tipo | Restricciones | Descripción |
|-------|------|---------------|-------------|
| `nombre` | String(100) | UNIQUE, NOT NULL | Nombre del perfil |
| `descripcion` | String(200) | - | Descripción del perfil |

**Índices:** Ninguno configurado

**Relaciones:**
- ← **EmpleadoEntity** (1:N)

**Ejemplo de uso:**
```java
PerfilEntity perfil = new PerfilEntity();
perfil.setNombre("Senior Developer");
perfil.setDescripcion("Desarrollador Senior con 5+ años experiencia");
```

---

### 5. **EmpleadoEntity** ⭐
**Tabla:** `empleados` | **Prefijo:** `emp_`

**Propósito:** Centro del sistema. Almacena información de empleados con múltiples relaciones.

**Campos:**
| Campo | Tipo | Restricciones | Descripción |
|-------|------|---------------|-------------|
| `compania_id` | FK | NOT NULL | Referencia a CompaniaEntity |
| `perfil_id` | FK | - | Referencia a PerfilEntity |
| `nombreCompleto` | String(150) | NOT NULL | Nombre completo |
| `curp` | String(18) | UNIQUE | CURP del empleado |
| `rfc` | String(13) | UNIQUE | RFC del empleado |
| `telefono` | String(20) | - | Teléfono personal |
| `email` | String(100) | - | Email corporativo |
| `direccion` | String(200) | - | Dirección del empleado |
| `tipoRecurso` | String(20) | - | Tipo de recurso (Administrativo o Tecnico) |
| `nss` | String(20) | - | Número de seguridad social |
| `fechaAlta` | LocalDate | - | Fecha de alta en compañía |
| `fechaBaja` | LocalDate | - | Fecha de baja (si aplica) |

**Índices:**
- `idx_emp_estatus` en `estatus`
- `idx_emp_compania` en `compania_id`

**Relaciones:**
- → **CompaniaEntity** (ManyToOne) ⚠️ NOT NULL
- → **PerfilEntity** (ManyToOne)
- ← **TarifaEntity** (1:N)
- ← **EmpleadoProyectoEntity** (1:N)
- ← **HorasTrabajadasEntity** (1:N)
- ← **HorasMesRecursoEntity** (1:N)
- ← **VacacionEntity** (1:N)
- ← **LiderPorCompaniaEntity** (1:N)
- ← **PagoEntity** (1:N)
- ← **ReporteMensualEntity** (1:N)
- ← **ProveedorEntity** (similar structure) (1:N)

**Ejemplo de uso:**
```java
EmpleadoEntity empleado = new EmpleadoEntity();
empleado.setCompania(companiaEntity); // Requerido
empleado.setPerfil(perfilEntity);
empleado.setNombreCompleto("Juan Pérez García");
empleado.setCurp("PEGJ900315HDFRRR09");
empleado.setRfc("PEGJ900315ABC");
empleado.setEmail("juan.perez@padsa.com");
empleado.setFechaAlta(LocalDate.of(2023, 1, 15));
```

---

### 6. **ProveedorEntity**
**Tabla:** `proveedores` | **Prefijo:** `pro_`

**Propósito:** Similar a EmpleadoEntity pero para proveedores externos.

**Campos:**
| Campo | Tipo | Restricciones | Descripción |
|-------|------|---------------|-------------|
| `compania_id` | FK | NOT NULL | Referencia a CompaniaEntity |
| `nombreCompleto` | String(150) | - | Nombre del proveedor |
| `curp` | String(18) | UNIQUE | CURP |
| `rfc` | String(13) | UNIQUE | RFC |
| `telefono` | String(20) | - | Teléfono |
| `email` | String(100) | - | Email |
| `direccion` | String(200) | - | Dirección |
| `tipoRecurso` | Boolean | - | Tipo de recurso |
| `nss` | String(20) | - | NSS |

**Relaciones:**
- → **CompaniaEntity** (ManyToOne) ⚠️ NOT NULL

---

### 7. **ProyectoEntity** ⭐
**Tabla:** `proyectos` | **Prefijo:** `pry_`

**Propósito:** Define proyectos en los que se asignan empleados.

**Campos:**
| Campo | Tipo | Restricciones | Descripción |
|-------|------|---------------|-------------|
| `cliente_id` | FK | NOT NULL | Referencia a ClienteEntity |
| `nombre` | String(150) | NOT NULL | Nombre del proyecto |
| `fechaInicio` | LocalDate | - | Fecha de inicio |
| `fechaFin` | LocalDate | - | Fecha de fin |
| `jiraId` | String(50) | UNIQUE | ID de Jira |
| `modalidad` | String(50) | - | Modalidad de trabajo |
| `director` | String(100) | - | Nombre del director |
| `gerente` | String(100) | - | Nombre del gerente |
| `areaNegocio` | String(100) | - | Área de negocio |
| `horasEstimadas` | Long | - | Horas estimadas totales |

**Índices:**
- `idx_pry_cliente` en `cliente_id`

**Relaciones:**
- → **ClienteEntity** (ManyToOne) ⚠️ NOT NULL
- ← **TarifaEntity** (1:N)
- ← **EmpleadoProyectoEntity** (1:N)
- ← **HorasTrabajadasEntity** (1:N)
- ← **HorasMesRecursoEntity** (1:N)
- ← **PagoEntity** (1:N)

**Ejemplo de uso:**
```java
ProyectoEntity proyecto = new ProyectoEntity();
proyecto.setCliente(clienteEntity); // Requerido
proyecto.setNombre("Sistema CRM 2024");
proyecto.setFechaInicio(LocalDate.of(2024, 1, 1));
proyecto.setFechaFin(LocalDate.of(2024, 12, 31));
proyecto.setJiraId("PROJ-001");
```

---

### 8. **TarifaEntity**
**Tabla:** `tarifas` | **Prefijo:** `tar_`

**Propósito:** Define tarifas de empleados en proyectos específicos.

**Campos - Tarifa Básica:**
| Campo | Tipo | Restricciones | Descripción |
|-------|------|---------------|-------------|
| `proyecto_id` | FK | NOT NULL | Referencia a ProyectoEntity |
| `empleado_id` | FK | NOT NULL | Referencia a EmpleadoEntity |
| `tarifaHora` | BigDecimal(10,2) | - | Tarifa por hora |
| `tarifaAlianza` | BigDecimal(10,2) | - | Tarifa para alianza |
| `tarifaAxity` | BigDecimal(10,2) | - | Tarifa Axity |
| `nivelDescuento` | BigDecimal(5,2) | - | Nivel de descuento (%) |

**Campos - Asignación de Equipo:**
| Campo | Tipo | Descripción |
|-------|------|-------------|
| `equipoAlianza` | String(100) | Equipo asignado de Alianza |
| `fechaAsignacionEquipo` | LocalDate | Fecha de asignación |
| `fechaArrendamiento` | LocalDate | Fecha de arrendamiento |

**Campos - Estimaciones de Cobro:**
| Campo | Tipo | Descripción |
|-------|------|-------------|
| `montoEstimadoCobro` | BigDecimal(12,2) | Primera estimación de cobro |
| `montoEstimadoCobro2` | BigDecimal(12,2) | Segunda estimación |
| `montoEstimadoCobro3` | BigDecimal(12,2) | Tercera estimación |
| `montoRealFacturar` | BigDecimal(12,2) | Monto real a facturar |
| `fechaUltimaModificacion` | LocalDate | Auditoría |
| `usuarioModificacion` | String(50) | Usuario que modificó |

**Relaciones:**
- → **ProyectoEntity** (ManyToOne) ⚠️ NOT NULL
- → **EmpleadoEntity** (ManyToOne) ⚠️ NOT NULL

**Ejemplo de uso:**
```java
TarifaEntity tarifa = new TarifaEntity();
tarifa.setProyecto(proyectoEntity); // Requerido
tarifa.setEmpleado(empleadoEntity); // Requerido
tarifa.setTarifaHora(BigDecimal.valueOf(500.00));
tarifa.setTarifaAlianza(BigDecimal.valueOf(450.00));
tarifa.setNivelDescuento(BigDecimal.valueOf(10.00));
```

---

### 9. **EmpleadoProyectoEntity**
**Tabla:** `empleado_proyecto` | **Prefijo:** `ep_`

**Propósito:** Relación muchos-a-muchos explícita entre empleados y proyectos.

**Campos:**
| Campo | Tipo | Restricciones | Descripción |
|-------|------|---------------|-------------|
| `empleado_id` | FK | NOT NULL | Referencia a EmpleadoEntity |
| `proyecto_id` | FK | NOT NULL | Referencia a ProyectoEntity |

**Restricciones Únicas:**
- UNIQUE CONSTRAINT en (empleado_id, proyecto_id)

**Relaciones:**
- → **EmpleadoEntity** (ManyToOne) ⚠️ NOT NULL
- → **ProyectoEntity** (ManyToOne) ⚠️ NOT NULL

**Nota:** Esta tabla es redundante ya que EmpleadoProyectoEntity solo sirve como puente. Típicamente, se usaría si solo se quiere registrar la asignación.

---

### 10. **HorasTrabajadasEntity**
**Tabla:** `horas_trabajadas` | **Prefijo:** `hor_`

**Propósito:** Registra horas trabajadas por empleado en un proyecto por período.

**Campos:**
| Campo | Tipo | Restricciones | Descripción |
|-------|------|---------------|-------------|
| `empleado_id` | FK | NOT NULL | Referencia a EmpleadoEntity |
| `proyecto_id` | FK | NOT NULL | Referencia a ProyectoEntity |
| `fecha` | LocalDate | - | Fecha del registro |
| `mes` | Short | - | Mes (1-12) |
| `anio` | Short | - | Año |
| `horas` | BigDecimal(10,2) | - | Horas trabajadas |
| `descripcion` | String(200) | - | Descripción del trabajo |

**Índices:**
- `idx_hor_empleado` en `empleado_id`
- `idx_hor_proyecto` en `proyecto_id`
- `idx_hor_mes_anio` en (mes, anio)

**Relaciones:**
- → **EmpleadoEntity** (ManyToOne) ⚠️ NOT NULL
- → **ProyectoEntity** (ManyToOne) ⚠️ NOT NULL

**Ejemplo de uso:**
```java
HorasTrabajadasEntity horas = new HorasTrabajadasEntity();
horas.setEmpleado(empleadoEntity);
horas.setProyecto(proyectoEntity);
horas.setFecha(LocalDate.of(2024, 3, 15));
horas.setMes((short) 3);
horas.setAnio((short) 2024);
horas.setHoras(BigDecimal.valueOf(8.00));
```

---

### 11. **HorasMesRecursoEntity** 🔴
**Tabla:** `horas_mes_recurso` | **Prefijo:** `hmr_`

**Propósito:** Registro detallado de horas de recursos con información de Axity.

**Campos:**
| Campo | Tipo | Restricciones | Descripción |
|-------|------|---------------|-------------|
| `empleado_id` | FK | NOT NULL | Referencia a EmpleadoEntity |
| `proyecto_id` | FK | NOT NULL | Referencia a ProyectoEntity |
| `proveedor` | String(100) | - | Proveedor |
| `fecha` | LocalDate | NOT NULL | Fecha del registro |
| `usuarioWindows` | String(50) | - | Usuario de Windows |
| `nombreProfesional` | String(150) | - | Nombre del profesional |
| `axityTribe` | String(100) | - | Tribe de Axity |
| `axitySquad` | String(100) | - | Squad de Axity |
| `lead` | String(100) | - | Lead del equipo |
| `wm` | String(100) | - | Work Manager |
| `techLead` | String(100) | - | Tech Lead |
| `idJira` | String(50) | - | ID de Jira |
| `nombreProyecto` | String(150) | - | Nombre del proyecto |
| `actividades` | String(500) | - | Actividades realizadas |
| `horas` | BigDecimal(10,2) | NOT NULL | Horas trabajadas |
| `entregables` | String(500) | - | Entregables |
| `comentarios` | String(500) | - | Comentarios |

**Índices:**
- `idx_hmr_fecha` en `fecha`
- `idx_hmr_empleado` en `empleado_id`
- `idx_hmr_proyecto` en `proyecto_id`

**Relaciones:**
- → **EmpleadoEntity** (ManyToOne) ⚠️ NOT NULL
- → **ProyectoEntity** (ManyToOne) ⚠️ NOT NULL

**📌 Usado para:** Import de Excel, reportes detallados de recursos

---

### 12. **VacacionEntity**
**Tabla:** `vacaciones` | **Prefijo:** `vac_`

**Propósito:** Registra períodos de vacaciones de empleados.

**Campos:**
| Campo | Tipo | Restricciones | Descripción |
|-------|------|---------------|-------------|
| `empleado_id` | FK | NOT NULL | Referencia a EmpleadoEntity |
| `fechaInicio` | LocalDate | - | Fecha de inicio de vacaciones |
| `fechaFin` | LocalDate | - | Fecha de fin de vacaciones |
| `dias` | Integer | - | Total de días |
| `descripcion` | String(200) | - | Descripción/motivo |

**Relaciones:**
- → **EmpleadoEntity** (ManyToOne) ⚠️ NOT NULL

---

### 13. **LiderPorCompaniaEntity**
**Tabla:** `lider_compania` | **Prefijo:** `lid_`

**Propósito:** Define líderes (por tipo) en compañías.

**Campos:**
| Campo | Tipo | Restricciones | Descripción |
|-------|------|---------------|-------------|
| `empleado_id` | FK | NOT NULL | Referencia a EmpleadoEntity |
| `compania_id` | FK | NOT NULL | Referencia a CompaniaEntity |
| `tipoLider` | String(50) | NOT NULL | Tipo de liderazgo |

**Restricciones Únicas:**
- UNIQUE en (empleado_id, compania_id, tipoLider)

**Relaciones:**
- → **EmpleadoEntity** (ManyToOne) ⚠️ NOT NULL
- → **CompaniaEntity** (ManyToOne) ⚠️ NOT NULL

---

### 14. **PagoEntity**
**Tabla:** `pagos` | **Prefijo:** `pag_`

**Propósito:** Registra pagos mensuales a empleados por proyecto.

**Campos:**
| Campo | Tipo | Restricciones | Descripción |
|-------|------|---------------|-------------|
| `empleado_id` | FK | NOT NULL | Referencia a EmpleadoEntity |
| `proyecto_id` | FK | NOT NULL | Referencia a ProyectoEntity |
| `mes` | Short | - | Mes de pago |
| `anio` | Short | - | Año de pago |
| `totalHoras` | BigDecimal(10,2) | - | Total de horas trabajadas |
| `tarifaHora` | BigDecimal(10,2) | - | Tarifa por hora aplicada |
| `montoTotal` | BigDecimal(12,2) | - | Monto total a pagar |

**Restricciones Únicas:**
- UNIQUE en (empleado_id, proyecto_id, mes, anio)

**Índices:**
- `idx_pag_empleado` en `empleado_id`
- `idx_pag_proyecto` en `proyecto_id`

**Relaciones:**
- → **EmpleadoEntity** (ManyToOne) ⚠️ NOT NULL
- → **ProyectoEntity** (ManyToOne) ⚠️ NOT NULL

---

### 15. **ReporteMensualEntity**
**Tabla:** `reporte_mensual` | **Prefijo:** `rep_`

**Propósito:** Reporte mensual de actividades y horas de recursos.

**Campos:**
| Campo | Tipo | Restricciones | Descripción |
|-------|------|---------------|-------------|
| `empleado_id` | FK | - | Referencia a EmpleadoEntity |
| `fecha` | LocalDate | - | Fecha del reporte |
| `usuarioWindows` | String(50) | - | Usuario de Windows |
| `nombreProfesional` | String(150) | - | Nombre del profesional |
| `proyectoNombre` | String(150) | - | Nombre del proyecto |
| `jiraId` | String(50) | - | ID de Jira |
| `actividades` | TEXT | - | Actividades realizadas |
| `horas` | BigDecimal(10,2) | - | Horas totales |
| `entregables` | TEXT | - | Entregables |
| `comentarios` | TEXT | - | Comentarios |

**Relaciones:**
- → **EmpleadoEntity** (ManyToOne)

---

## 🔗 Relaciones y Dependencias

### Matriz de Relaciones

```
ENTIDAD                  RELACIONES
───────────────────────────────────────────────────────────
CompaniaEntity          ← EmpleadoEntity (1:N)
                        ← ProveedorEntity (1:N)
                        ← LiderPorCompaniaEntity (1:N)

ClienteEntity           ← ProyectoEntity (1:N)

UsuarioEntity           (Sin relaciones)

PerfilEntity            ← EmpleadoEntity (1:N)

EmpleadoEntity ⭐       → CompaniaEntity (N:1) ⚠️
                        → PerfilEntity (N:1)
                        ← TarifaEntity (1:N)
                        ← EmpleadoProyectoEntity (1:N)
                        ← HorasTrabajadasEntity (1:N)
                        ← HorasMesRecursoEntity (1:N)
                        ← VacacionEntity (1:N)
                        ← LiderPorCompaniaEntity (1:N)
                        ← PagoEntity (1:N)
                        ← ReporteMensualEntity (1:N)

ProveedorEntity         → CompaniaEntity (N:1) ⚠️

ProyectoEntity ⭐       → ClienteEntity (N:1) ⚠️
                        ← TarifaEntity (1:N)
                        ← EmpleadoProyectoEntity (1:N)
                        ← HorasTrabajadasEntity (1:N)
                        ← HorasMesRecursoEntity (1:N)
                        ← PagoEntity (1:N)

TarifaEntity            → ProyectoEntity (N:1) ⚠️
                        → EmpleadoEntity (N:1) ⚠️

EmpleadoProyectoEntity  → EmpleadoEntity (N:1) ⚠️
                        → ProyectoEntity (N:1) ⚠️

HorasTrabajadasEntity   → EmpleadoEntity (N:1) ⚠️
                        → ProyectoEntity (N:1) ⚠️

HorasMesRecursoEntity   → EmpleadoEntity (N:1) ⚠️
                        → ProyectoEntity (N:1) ⚠️

VacacionEntity          → EmpleadoEntity (N:1) ⚠️

LiderPorCompaniaEntity  → EmpleadoEntity (N:1) ⚠️
                        → CompaniaEntity (N:1) ⚠️

PagoEntity              → EmpleadoEntity (N:1) ⚠️
                        → ProyectoEntity (N:1) ⚠️

ReporteMensualEntity    → EmpleadoEntity (N:1)
```

### Campos Clave

| Relación | Campo FK | Tabla Destino | Requerida |
|----------|----------|---------------|-----------|
| CompaniaEntity → Empleado | compania_id | empleados | ⚠️ NOT NULL |
| Empleado → Perfil | perfil_id | perfiles | - |
| Proyecto → Cliente | cliente_id | clientes | ⚠️ NOT NULL |
| Tarifa → Proyecto | proyecto_id | proyectos | ⚠️ NOT NULL |
| Tarifa → Empleado | empleado_id | empleados | ⚠️ NOT NULL |
| HorasTrabajadas → Empleado | empleado_id | empleados | ⚠️ NOT NULL |
| HorasTrabajadas → Proyecto | proyecto_id | proyectos | ⚠️ NOT NULL |
| HorasMesRecurso → Empleado | empleado_id | empleados | ⚠️ NOT NULL |
| HorasMesRecurso → Proyecto | proyecto_id | proyectos | ⚠️ NOT NULL |
| Vacacion → Empleado | empleado_id | empleados | ⚠️ NOT NULL |
| Pago → Empleado | empleado_id | empleados | ⚠️ NOT NULL |
| Pago → Proyecto | proyecto_id | proyectos | ⚠️ NOT NULL |
| LiderCompania → Empleado | empleado_id | empleados | ⚠️ NOT NULL |
| LiderCompania → Compania | compania_id | companias | ⚠️ NOT NULL |

---

## 📊 Diagrama de Relaciones

```
┌─────────────────────────────────────────────────────────────────────┐
│                    SISTEMA PADSA - DIAGRAMA ER                      │
└─────────────────────────────────────────────────────────────────────┘

                          ┌──────────────┐
                          │   USUARIO    │
                          │ (usr_id)     │
                          │ - username   │
                          │ - password   │
                          │ - rol        │
                          └──────────────┘


         ┌────────────────────┬────────────────────────────────┐
         │                    │                                │
    ┌─────────────┐      ┌──────────────┐          ┌──────────────┐
    │  COMPANIA   │      │   PERFIL     │          │   CLIENTE    │
    │ (com_id)    │      │ (per_id)     │          │ (cli_id)     │
    │ - nombre    │      │ - nombre     │          │ - nombre     │
    │ - rfc       │      │ - desc       │          │ - rfc        │
    └─────────────┘      └──────────────┘          └──────────────┘
         ▲                     ▲                           ▲
         │ 1:N                 │ 1:N                       │ 1:N
         │                     │                           │
    ┌────────────────────────────┬────────────────────────────────────┐
    │        EMPLEADO ⭐         │         PROYECTO ⭐                │
    │         (emp_id)          │          (pry_id)                  │
    │ - nombreCompleto  ◄────┐  │ - nombre                           │
    │ - email           ◄─┐  │  │ - fechaInicio                      │
    │ - fechaAlta       │  │  │  │ - jiraId                          │
    │ - tipoRecurso     │  │  │  │ - director                        │
    └────────────────────────────┬────────────────────────────────────┘
         ▲                    │           ▲
         │ 1:N             N:1│           │ 1:N
         │                    │           │
    ┌────────────────────────────┴────────────────────────────────────┐
    │                                                                   │
    │    ┌──────────────────┐      ┌──────────────────┐              │
    │    │     TARIFA       │      │ EMPLEADO_PROYECTO│              │
    │    │   (tar_id)       │      │      (ep_id)     │              │
    │    │ - tarifaHora     │      │                  │              │
    │    │ - equipoAlianza  │      │                  │              │
    │    │ - montoEstimado  │      │                  │              │
    │    └──────────────────┘      └──────────────────┘              │
    │           ▲                          ▲                          │
    │           │ 1:N                      │ 1:N                      │
    │           │                          │                          │
    │    ┌─────────────────────────────────────────────────────┐    │
    │    │  HORAS_TRABAJADAS  │  HORAS_MES_RECURSO  │ PAGO    │    │
    │    │     (hor_id)       │     (hmr_id)        │(pag_id) │    │
    │    │ - fecha            │ - usuarioWindows    │- mes    │    │
    │    │ - mes/anio         │ - axityTribe        │- tarifa │    │
    │    │ - horas            │ - actividades       │- monto  │    │
    │    │ - descripcion      │ - horas             │         │    │
    │    └─────────────────────────────────────────────────────┘    │
    │           ▲                          ▲                          │
    │           │ 1:N                      │ 1:N                      │
    │           │                          │                          │
    └───────────┼──────────────────────────┼──────────────────────────┘
                │                          │
                │ 1:N                 1:N │
                │                        │
         ┌──────────────────┐  ┌──────────────────┐
         │  VACACION        │  │ LIDER_COMPANIA   │
         │  (vac_id)        │  │   (lid_id)       │
         │ - fechaInicio    │  │ - tipoLider      │
         │ - fechaFin       │  │ (emp+comp unique)│
         │ - dias           │  └──────────────────┘
         └──────────────────┘         ▲ 1:N
                                      │
                      ┌───────────────┘
                      │
         ┌──────────────────────┐
         │ REPORTE_MENSUAL      │
         │   (rep_id)           │
         │ - usuarioWindows     │
         │ - actividades        │
         │ - horas              │
         │ - entregables        │
         └──────────────────────┘


PROVEEDOR (similar a EmpleadoEntity pero para proveedores externos)
         (pro_id)
         ▲
         │ 1:N
         │
      [CompaniaEntity]
```

---

## 🔑 Constraints y Restricciones

### Primary Keys
- Todas las entidades: `id` (Long, auto-incrementado)

### Unique Constraints
| Tabla | Columna(s) | Descripción |
|-------|-----------|-------------|
| BaseEntity | `clave` | Clave única (business key) |
| CompaniaEntity | `rfc` | RFC de compañía |
| ClienteEntity | `rfc` | RFC de cliente |
| UsuarioEntity | `username` | Username único |
| PerfilEntity | `nombre` | Nombre de perfil único |
| EmpleadoEntity | `curp`, `rfc` | CURP y RFC únicos |
| ProveedorEntity | `curp`, `rfc` | CURP y RFC únicos |
| ProyectoEntity | `jiraId` | ID de Jira único |
| EmpleadoProyectoEntity | `(empleado_id, proyecto_id)` | Evita duplicados |
| LiderPorCompaniaEntity | `(empleado_id, compania_id, tipoLider)` | Un solo líder por tipo |
| PagoEntity | `(empleado_id, proyecto_id, mes, anio)` | Un solo pago por período |
| UsuarioEntity | `username` | UK_usuarios_username |

### Foreign Keys (NOT NULL)
| Tabla | FK | Referencia | Acción |
|-------|----|------------|--------|
| EmpleadoEntity | compania_id | CompaniaEntity | CASCADE |
| ProveedorEntity | compania_id | CompaniaEntity | CASCADE |
| ProyectoEntity | cliente_id | ClienteEntity | CASCADE |
| TarifaEntity | proyecto_id | ProyectoEntity | CASCADE |
| TarifaEntity | empleado_id | EmpleadoEntity | CASCADE |
| EmpleadoProyectoEntity | empleado_id | EmpleadoEntity | CASCADE |
| EmpleadoProyectoEntity | proyecto_id | ProyectoEntity | CASCADE |
| HorasTrabajadasEntity | empleado_id | EmpleadoEntity | CASCADE |
| HorasTrabajadasEntity | proyecto_id | ProyectoEntity | CASCADE |
| HorasMesRecursoEntity | empleado_id | EmpleadoEntity | CASCADE |
| HorasMesRecursoEntity | proyecto_id | ProyectoEntity | CASCADE |
| VacacionEntity | empleado_id | EmpleadoEntity | CASCADE |
| LiderPorCompaniaEntity | empleado_id | EmpleadoEntity | CASCADE |
| LiderPorCompaniaEntity | compania_id | CompaniaEntity | CASCADE |
| PagoEntity | empleado_id | EmpleadoEntity | CASCADE |
| PagoEntity | proyecto_id | ProyectoEntity | CASCADE |

---

## 📈 Estrategia de Auditoría

Todas las entidades heredan campos de auditoría de `AuditableEntity`:

| Campo | Tipo | Actualización |
|-------|------|--------------|
| `createdAt` | LocalDateTime | Automática al crear (JPA @CreationTimestamp) |
| `updatedAt` | LocalDateTime | Automática al actualizar (JPA @UpdateTimestamp) |
| `createdBy` | String | Manual o automática vía AuditingConfig |
| `updatedBy` | String | Manual o automática vía AuditingConfig |

**Configuración:**
- Ubicada en: `com.padsa.recursos.config.AuditingConfig`
- Proporciona: EntityAuditorAware para capturar usuario actual

---

## 🔍 Índices de Performance

| Tabla | Índice | Columnas | Razón |
|-------|--------|----------|-------|
| empleados | idx_emp_estatus | estatus | Queries por estado |
| empleados | idx_emp_compania | compania_id | Empleados por compañía |
| clientes | idx_cli_estatus | estatus | Queries por estado |
| proyectos | idx_pry_cliente | cliente_id | Proyectos por cliente |
| horas_trabajadas | idx_hor_empleado | empleado_id | Historial de horas |
| horas_trabajadas | idx_hor_proyecto | proyecto_id | Horas por proyecto |
| horas_trabajadas | idx_hor_mes_anio | mes, anio | Reportes mensuales |
| horas_mes_recurso | idx_hmr_fecha | fecha | Filtros por fecha |
| horas_mes_recurso | idx_hmr_empleado | empleado_id | Cargas de empleado |
| horas_mes_recurso | idx_hmr_proyecto | proyecto_id | Cargas de proyecto |
| pagos | idx_pag_empleado | empleado_id | Pagos por empleado |
| pagos | idx_pag_proyecto | proyecto_id | Pagos por proyecto |

---

## 💡 Patrones de Uso

### Creación de Empleado
```java
// 1. Crear compañía
CompaniaEntity compania = new CompaniaEntity();
compania.setNombre("PADSA");
compania.setClave("COM001");
companiaRepository.save(compania);

// 2. Crear perfil
PerfilEntity perfil = new PerfilEntity();
perfil.setNombre("Senior Developer");
perfil.setClave("PERF001");
perfilRepository.save(perfil);

// 3. Crear empleado
EmpleadoEntity empleado = new EmpleadoEntity();
empleado.setCompania(compania); // ⚠️ Requerido
empleado.setPerfil(perfil);
empleado.setNombreCompleto("Juan Pérez");
empleado.setClave("EMP001");
empleadoRepository.save(empleado);
```

### Creación de Proyecto
```java
// 1. Crear cliente
ClienteEntity cliente = new ClienteEntity();
cliente.setNombre("Empresa XYZ");
cliente.setClave("CLI001");
clienteRepository.save(cliente);

// 2. Crear proyecto
ProyectoEntity proyecto = new ProyectoEntity();
proyecto.setCliente(cliente); // ⚠️ Requerido
proyecto.setNombre("CRM 2024");
proyecto.setClave("PRY001");
proyectoRepository.save(proyecto);
```

### Asignación de Tarifa
```java
TarifaEntity tarifa = new TarifaEntity();
tarifa.setProyecto(proyecto); // ⚠️ Requerido
tarifa.setEmpleado(empleado); // ⚠️ Requerido
tarifa.setTarifaHora(BigDecimal.valueOf(500.00));
tarifa.setClave("TAR001");
tarifaRepository.save(tarifa);
```

### Registro de Horas Trabajadas
```java
HorasTrabajadasEntity horas = new HorasTrabajadasEntity();
horas.setEmpleado(empleado); // ⚠️ Requerido
horas.setProyecto(proyecto); // ⚠️ Requerido
horas.setFecha(LocalDate.of(2024, 3, 15));
horas.setMes((short) 3);
horas.setAnio((short) 2024);
horas.setHoras(BigDecimal.valueOf(8.00));
horas.setClave("HOR001");
horasRepository.save(horas);
```

---

## ⚠️ Notas Importantes

1. **Estatus Heredado:**
   - Todas las entidades heredan el campo `estatus` de BaseEntity
   - Valores: A (Activo), I (Inactivo), P (Pendiente)
   - El soft delete se implementa en nivel de aplicación usando especificaciones

2. **Relaciones Lazy:**
   - Todas las relaciones @ManyToOne usan `FetchType.LAZY`
   - Evita cargas innecesarias de datos
   - Usar `.getProyecto()` solo cuando se necesite

3. **Campos Requeridos (NOT NULL):**
   - CompaniaEntity ← EmpleadoEntity (compania_id)
   - ClienteEntity ← ProyectoEntity (cliente_id)
   - ProyectoEntity ← TarifaEntity (proyecto_id)
   - EmpleadoEntity ← TarifaEntity (empleado_id)
   - Todos los otros campos en relaciones N:1 que ven "1:N"

4. **Clave Única (Business Key):**
   - Campo `clave` en cada entidad debe ser único
   - Se usa para identificar negocios (no técnico como el ID)
   - Importante para integraciones y auditoría

5. **Auditoría Automática:**
   - `createdAt`, `updatedAt`, `createdBy`, `updatedBy` se manejan automáticamente
   - Configuración en `AuditingConfig`

---

## 📎 Referencias

- **Ubicación de entidades:** `src/main/java/com/padsa/recursos/model/entity/`
- **Configuración de auditoría:** `src/main/java/com/padsa/recursos/config/AuditingConfig.java`
- **Especificaciones:** `src/main/java/com/padsa/recursos/repository/`

