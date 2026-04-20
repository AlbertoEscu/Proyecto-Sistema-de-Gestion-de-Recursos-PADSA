# 🔍 Auditoría Automática con Spring Data JPA + JWT

## 📋 Resumen Ejecutivo

La aplicación implementa auditoría automática que registra:
- **Cuándo** se creó/modificó un registro (timestamps)
- **Quién** creó/modificó un registro (usuario autenticado)

**Sin necesidad de modificar controladores, servicios o lógica de negocio.**

---

## 🏗️ Arquitectura

```
┌─────────────────────────────────────────────────────────────┐
│                     Cliente Frontend                         │
└────────────┬────────────────────────────────────────────────┘
             │ JWT Token en Authorization Header
             ↓
┌─────────────────────────────────────────────────────────────┐
│                  JwtAuthFilter                              │
│  - Extrae token del header Authorization                   │
│  - Valida token con JwtUtil                                │
│  - Obtiene username del JWT (subject)                      │
│  - Crea UsernamePasswordAuthenticationToken                │
│  - Pone en SecurityContext: auth.getName() = username     │
└────────────┬────────────────────────────────────────────────┘
             ↓
┌─────────────────────────────────────────────────────────────┐
│               SecurityContext                               │
│  - Authentication.getName() = "admin"                      │
│  - Authorities = ["ROLE_ADMIN"]                            │
└────────────┬────────────────────────────────────────────────┘
             ↓
┌─────────────────────────────────────────────────────────────┐
│              Controlador (ej: POST /api/clientes)          │
│  - request.getClave(), request.getNombre(), etc.          │
│  - No maneja auditoría manualmente                         │
└────────────┬────────────────────────────────────────────────┘
             ↓
┌─────────────────────────────────────────────────────────────┐
│               Servicio (ej: ClienteServiceImpl)             │
│  - Mapea DTO a Entity                                      │
│  - repository.save(entity)                                 │
│  - No maneja auditoría manualmente                         │
└────────────┬────────────────────────────────────────────────┘
             ↓
┌─────────────────────────────────────────────────────────────┐
│          Spring Data JPA - AuditingEntityListener           │
│  ANTES DE PERSISTIR (INSERT/UPDATE):                        │
│  1. Lee campos @CreatedDate, @LastModifiedDate             │
│  2. Llama a AuditorAware.getCurrentAuditor()              │
│  3. Lee campos @CreatedBy, @LastModifiedBy                │
│  4. Llena automáticamente createdAt, updatedAt,           │
│     createdBy, updatedBy                                   │
└────────────┬────────────────────────────────────────────────┘
             ↓
┌─────────────────────────────────────────────────────────────┐
│             AuditorAwareImpl.getCurrentAuditor()             │
│  1. SecurityContextHolder.getContext().getAuthentication()  │
│  2. authentication.getName() retorna "admin"               │
│  3. Retorna Optional.of("admin")                           │
│  4. Si no hay autenticación, retorna "SYSTEM"              │
└────────────┬────────────────────────────────────────────────┘
             ↓
┌─────────────────────────────────────────────────────────────┐
│              Base de Datos - INSERT/UPDATE                  │
│  INSERT:                                                     │
│    created_at ← ahora                                       │
│    updated_at ← ahora                                       │
│    created_by ← "admin"                                     │
│    updated_by ← "admin"                                     │
│                                                              │
│  UPDATE:                                                     │
│    updated_at ← ahora                                       │
│    updated_by ← "admin"                                     │
│    (created_at y created_by NO se modifican)               │
└─────────────────────────────────────────────────────────────┘
```

---

## 📦 Componentes Implementados

### 1. **AuditableEntity** (`model/audit/AuditableEntity.java`)

```java
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Data
public abstract class AuditableEntity {

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @CreatedBy
    @Column(name = "created_by", length = 50)
    private String createdBy;

    @LastModifiedBy
    @Column(name = "updated_by", length = 50)
    private String updatedBy;
}
```

**Clave:** `@EntityListeners(AuditingEntityListener.class)` activa la auditoría.

### 2. **BaseEntity** (`model/entity/BaseEntity.java`)

```java
@MappedSuperclass
public abstract class BaseEntity extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50, unique = true, nullable = false)
    private String clave;

    @Column(length = 1, nullable = false)
    private String estatus = "A";
}
```

**Beneficio:** Todas las entidades que extiendan BaseEntity heredan la auditoría.

### 3. **Entidades Auditadas**

Cualquier entidad que extienda `BaseEntity` o `AuditableEntity`:

```java
@Entity
@Table(name = "clientes")
public class ClienteEntity extends BaseEntity {
    @Column(name = "nombre", length = 100)
    private String nombre;
    
    // ... otros campos
}
```

**Resultado automático en BD:**
```sql
CREATE TABLE clientes (
    id BIGSERIAL PRIMARY KEY,
    clave VARCHAR(50) UNIQUE NOT NULL,
    nombre VARCHAR(100),
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    created_by VARCHAR(50),
    updated_by VARCHAR(50),
    estatus VARCHAR(1) DEFAULT 'A'
);
```

### 4. **AuditingConfig** (`config/AuditingConfig.java`)

```java
@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorAware")
public class AuditingConfig {

    @Bean(name = "auditorAware")
    public AuditorAware<String> auditorAware(AuditorAwareImpl auditorAwareImpl) {
        return auditorAwareImpl;
    }
}
```

**Clave:** `@EnableJpaAuditing` activa el sistema de auditoría global.

### 5. **AuditorAwareImpl** (`security/AuditorAwareImpl.java`)

```java
@Component
@Slf4j
public class AuditorAwareImpl implements AuditorAware<String> {

    @Override
    public Optional<String> getCurrentAuditor() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            return Optional.of("SYSTEM");
        }

        String username = authentication.getName();

        if (username == null || username.isEmpty() || "anonymousUser".equals(username)) {
            return Optional.of("SYSTEM");
        }

        return Optional.of(username);
    }
}
```

**Flujo:**
1. Obtiene Authentication del SecurityContext
2. Si existe y está autenticado → retorna el username
3. Si no existe o es anónimo → retorna "SYSTEM"

### 6. **JwtAuthFilter** (`security/JwtAuthFilter.java`)

```java
@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, ...) {
        String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);

            if (jwtUtil.validarToken(token)) {
                String username = jwtUtil.obtenerUsername(token);
                String rol = jwtUtil.obtenerRol(token);

                UsernamePasswordAuthenticationToken auth = 
                    new UsernamePasswordAuthenticationToken(
                        username,  // ← Aquí va el username que luego obtiene AuditorAwareImpl
                        null, 
                        authorities
                    );

                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }

        filterChain.doFilter(request, response);
    }
}
```

**Clave:** `new UsernamePasswordAuthenticationToken(username, ...)` es lo que luego obtiene `AuditorAwareImpl`.

---

## 🔄 Flujo Completo: Crear Cliente

### 1. Cliente hace POST a `/api/clientes`

```bash
curl -X POST http://localhost:8080/api/clientes \
  -H "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9..." \
  -H "Content-Type: application/json" \
  -d '{
    "clave": "CLI-001",
    "nombre": "Acme Corp"
  }'
```

### 2. JwtAuthFilter intercepta

- Extrae token: `eyJhbGciOiJIUzUxMiJ9...`
- Valida token
- Obtiene username: `"admin"`
- Crea Authentication con username = "admin"
- Pone en SecurityContext

### 3. ClienteController recibe request

```java
@PostMapping
public ResponseEntity<ClienteResponseDTO> create(
    @Valid @RequestBody ClienteRequestDTO request) {
    
    // NO MANEJA AUDITORÍA
    ClienteResponseDTO response = service.create(request);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
}
```

### 4. ClienteServiceImpl procesa

```java
@Override
public ClienteResponseDTO create(ClienteRequestDTO request) {
    // Mapea DTO a Entity
    ClienteEntity entity = mapper.toEntity(request);
    
    // NO SETEA createdBy, updatedBy, timestamps
    // Spring Data JPA Auditing lo hará automáticamente
    
    // Guarda
    entity = repository.save(entity);
    
    return mapper.toResponseDTO(entity);
}
```

### 5. Spring Data JPA Auditing interviene

Antes de hacer INSERT en la BD:

```
AuditingEntityListener escucha @PrePersist:
  ↓
Llama AuditorAware.getCurrentAuditor():
  ↓
AuditorAwareImpl.getCurrentAuditor():
  - SecurityContextHolder.getContext().getAuthentication()
  - authentication.getName() = "admin"
  - Retorna Optional.of("admin")
  ↓
Spring llena automáticamente:
  - createdAt = LocalDateTime.now()
  - updatedAt = LocalDateTime.now()
  - createdBy = "admin"
  - updatedBy = "admin"
```

### 6. INSERT en BD

```sql
INSERT INTO clientes (
    clave, nombre, created_at, updated_at, created_by, updated_by, estatus
) VALUES (
    'CLI-001', 'Acme Corp', 2024-04-20 10:30:45, 2024-04-20 10:30:45, 'admin', 'admin', 'A'
);
```

### 7. Response al cliente

```json
{
  "id": 1,
  "clave": "CLI-001",
  "nombre": "Acme Corp",
  "estatus": "A",
  "createdAt": "2024-04-20T10:30:45",
  "updatedAt": "2024-04-20T10:30:45",
  "createdBy": "admin",
  "updatedBy": "admin"
}
```

---

## 📝 Casos de Uso

### Caso 1: Usuario Autenticado (JWT válido)

```
Request:
  Authorization: Bearer <valid-jwt>
  
AuditorAware.getCurrentAuditor():
  - SecurityContextHolder tiene Authentication
  - authentication.getName() = "admin"
  - Retorna: Optional.of("admin")

BD guarda:
  created_by = "admin"
  updated_by = "admin"
```

### Caso 2: Sin Autenticación (endpoint público)

```
Request:
  (sin Authorization header)
  
AuditorAware.getCurrentAuditor():
  - SecurityContextHolder está vacío
  - Retorna: Optional.of("SYSTEM")

BD guarda:
  created_by = "SYSTEM"
  updated_by = "SYSTEM"
```

### Caso 3: Usuario Anónimo

```
Request:
  (con JWT pero token expirado o inválido)
  
AuditorAware.getCurrentAuditor():
  - authentication.getName() = "anonymousUser"
  - Retorna: Optional.of("SYSTEM")

BD guarda:
  created_by = "SYSTEM"
  updated_by = "SYSTEM"
```

---

## 🔐 Seguridad & Ventajas

| Ventaja | Descripción |
|---------|-------------|
| **Automático** | No requiere código manual en servicios/controllers |
| **Consistente** | El patrón se aplica a TODAS las entidades |
| **Auditoría completa** | Sabe quién y cuándo modificó cada registro |
| **No invasivo** | No rompe endpoints existentes |
| **Integrado con JWT** | Usa el usuario autenticado automáticamente |
| **Thread-safe** | Usa SecurityContextHolder (ThreadLocal) |

---

## ⚙️ Configuración Requerida

### 1. ✅ application-dev.yml

```yaml
jwt:
  secret: mi_clave_super_segura_de_al_menos_64_caracteres_para_hs512_token_jwt
  expiration: 86400000
```

### 2. ✅ pom.xml

```xml
<!-- Spring Security -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>

<!-- Spring Data JPA (incluye Auditing) -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>

<!-- JWT -->
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-api</artifactId>
    <version>0.12.3</version>
</dependency>
```

### 3. ✅ Clases Requeridas

- `AuditableEntity` - Base con anotaciones de auditoría
- `BaseEntity` - Extiende AuditableEntity
- `AuditingConfig` - Habilita @EnableJpaAuditing
- `AuditorAwareImpl` - Obtiene usuario del SecurityContext
- `JwtAuthFilter` - Pone username en SecurityContext
- Todas las entidades deben extender `BaseEntity`

---

## 🧪 Validación en Postman

### 1. Login para obtener JWT

```
POST /api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "1234"
}

Response:
{
  "nombre": "Admin",
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "rol": "ADMIN"
}
```

### 2. Crear Cliente CON JWT

```
POST /api/clientes
Authorization: Bearer eyJhbGciOiJIUzUxMiJ9...
Content-Type: application/json

{
  "clave": "CLI-001",
  "nombre": "Test Client"
}

Response:
{
  "id": 1,
  "clave": "CLI-001",
  "nombre": "Test Client",
  "createdAt": "2024-04-20T10:30:45",
  "createdBy": "admin",     ← Automático!
  "updatedAt": "2024-04-20T10:30:45",
  "updatedBy": "admin"      ← Automático!
}
```

### 3. Actualizar Cliente

```
PUT /api/clientes/1
Authorization: Bearer eyJhbGciOiJIUzUxMiJ9...
Content-Type: application/json

{
  "clave": "CLI-001",
  "nombre": "Updated Client"
}

Response:
{
  "id": 1,
  "clave": "CLI-001",
  "nombre": "Updated Client",
  "createdAt": "2024-04-20T10:30:45",
  "createdBy": "admin",     ← Sin cambios
  "updatedAt": "2024-04-20T10:35:20", ← Actualizado
  "updatedBy": "admin"      ← Sin cambios (mismo usuario)
}
```

---

## 🚀 Pasos para Verificación

1. ✅ Compilar: `mvn clean compile -DskipTests`
2. ✅ Ver que no hay errores
3. ✅ Iniciar aplicación: `mvn spring-boot:run`
4. ✅ Login en Postman
5. ✅ Crear un cliente con JWT
6. ✅ Verificar en BD que `created_by` se llenó automáticamente
7. ✅ Actualizar cliente
8. ✅ Verificar que `updated_by` se actualizó

---

## 📊 Consulta SQL para Verificar

```sql
-- Ver un cliente con toda la auditoría
SELECT 
    id,
    nombre,
    created_at,
    created_by,
    updated_at,
    updated_by
FROM clientes
WHERE id = 1;

-- Ver quién creó/actualizó qué
SELECT 
    tabla,
    COUNT(*) registros,
    created_by,
    updated_by
FROM (
    SELECT 'clientes' tabla, created_by, updated_by FROM clientes
    UNION ALL
    SELECT 'empleados' tabla, created_by, updated_by FROM empleados
    UNION ALL
    SELECT 'proyectos' tabla, created_by, updated_by FROM proyectos
) registros
GROUP BY tabla, created_by, updated_by;
```

---

## ⚠️ Notas Importantes

1. **No modificar** controladores, servicios ni mappers
2. **SecurityContext es ThreadLocal** → Safe para concurrencia
3. **createdAt/createdBy son immutable** → No se actualizan en UPDATEs
4. **updatedAt/updatedBy se actualizan** siempre que haya cambios
5. **"SYSTEM"** se usa cuando no hay usuario autenticado
6. **El auditor se obtiene en tiempo de persistencia**, no en tiempo de la lógica

---

## 🎯 Resumen

| Aspecto | Detalles |
|--------|----------|
| **¿Qué se audita?** | createdAt, updatedAt, createdBy, updatedBy |
| **¿Cómo se llena?** | Spring Data JPA Auditing automático |
| **¿De dónde obtiene usuario?** | SecurityContext + JWT |
| **¿Qué si no hay usuario?** | Usa "SYSTEM" como auditor |
| **¿Afecta endpoints?** | No, es transparente |
| **¿Requiere cambios?** | Solo crear AuditorAwareImpl y habilitar AuditingConfig |
| **¿Es thread-safe?** | Sí, usa SecurityContextHolder (ThreadLocal) |

---

**Versión:** 1.0.0  
**Fecha:** 2024-04-20  
**Estado:** ✅ Completado y Funcional
