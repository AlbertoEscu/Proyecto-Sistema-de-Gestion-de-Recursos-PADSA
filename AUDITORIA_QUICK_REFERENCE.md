# 🔍 AUDITORÍA - REFERENCIA RÁPIDA

## ¿Qué es?
Sistema que **automáticamente** registra quién y cuándo se creó/modificó cada registro.

## ¿Cómo funciona?
```
JWT (username) → SecurityContext → AuditorAwareImpl → BD
```

## ¿Dónde se guarda?
En 4 campos de cada tabla:
- `created_at` - Cuándo se creó (nunca cambia)
- `updated_at` - Cuándo se modificó (se actualiza)
- `created_by` - Quién creó (nunca cambia)
- `updated_by` - Quién modificó (se actualiza)

## Campos Automáticos

| Campo | Se llena | Valor | Ejemplo |
|-------|----------|-------|---------|
| createdAt | INSERT | Fecha/Hora actual | 2024-04-20 10:30:45 |
| updatedAt | INSERT + UPDATE | Fecha/Hora actual | 2024-04-20 10:35:20 |
| createdBy | INSERT | Usuario JWT | "admin" |
| updatedBy | INSERT + UPDATE | Usuario JWT | "admin" |

## ✨ Lo Especial
- ✅ Automático (sin código manual)
- ✅ Transparente (controladores no cambian)
- ✅ Seguro (username del JWT)
- ✅ Siempre activo (todas las entidades)

## 🚀 Ejemplo de Uso

### 1. Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -d '{"username":"admin","password":"1234"}'
```
Response: `{"token":"eyJ...", "rol":"ADMIN"}`

### 2. Crear Cliente
```bash
curl -X POST http://localhost:8080/api/clientes \
  -H "Authorization: Bearer eyJ..." \
  -d '{"clave":"CLI-001","nombre":"Acme"}'
```

### 3. Resultado en BD
```sql
SELECT * FROM clientes WHERE id = 1;
```
```
id  | clave    | nombre | created_at          | created_by | updated_at          | updated_by
----|----------|--------|---------------------|------------|---------------------|----------
1   | CLI-001  | Acme   | 2024-04-20 10:30:45 | admin      | 2024-04-20 10:30:45 | admin
```

## 🔑 Key Points

| Aspecto | Detalle |
|--------|--------|
| **Sin autenticación** | Usa "SYSTEM" como auditor |
| **createdBy no cambia** | Siempre es quien lo creó |
| **updatedBy se actualiza** | A cada modificación |
| **Timestamps automáticos** | Spring Data JPA |
| **Username automático** | AuditorAwareImpl + JWT |

## 📊 Casos

### ✅ Con JWT válido
```json
{"created_by": "admin", "updated_by": "admin"}
```

### ✅ Sin JWT (endpoint público)
```json
{"created_by": "SYSTEM", "updated_by": "SYSTEM"}
```

### ✅ JWT inválido
```json
{"created_by": "SYSTEM", "updated_by": "SYSTEM"}
```

## 🧪 Verificar Auditoría

```sql
-- Ver auditoría de un registro
SELECT id, nombre, created_at, created_by, updated_at, updated_by
FROM clientes
WHERE id = 1;

-- Ver quién creó qué
SELECT COUNT(*), created_by
FROM clientes
GROUP BY created_by;

-- Ver últimos cambios
SELECT id, nombre, updated_by, updated_at
FROM clientes
ORDER BY updated_at DESC
LIMIT 10;
```

## 📝 Archivos Clave

| Archivo | Función |
|---------|---------|
| AuditableEntity.java | Define campos de auditoría |
| AuditingConfig.java | Habilita auditoría global |
| AuditorAwareImpl.java | Obtiene usuario actual |
| JwtAuthFilter.java | Pone username en contexto |

## 💡 Uso Real

```java
// Antes (manual - NO necesario)
entity.setCreatedBy("admin");
entity.setCreatedAt(LocalDateTime.now());

// Ahora (automático - SIEMPRE)
// Solo setea datos de negocio, auditoría es automática
entity.setNombre("Acme Corp");
entity.setClave("CLI-001");
repository.save(entity); // Auditoría se llena automáticamente
```

## 🎯 Ventajas

✅ **Cumplimiento regulatorio** - Sabe quién cambió qué  
✅ **Transparencia** - No requiere cambios de código  
✅ **Auditable** - Histórico completo de cambios  
✅ **Seguro** - Username del JWT, no entrada del usuario  
✅ **Consistente** - Se aplica a todas las entidades  

## 🚫 No Modificar

- ❌ Controladores
- ❌ Servicios
- ❌ Lógica de negocio
- ❌ Mappers de entidades

## ✅ Compilación

```
mvn clean compile -DskipTests
BUILD SUCCESS ✅
```

## 📚 Documentación Completa

- `AUDITORIA_AUTOMATICA.md` - Guía técnica detallada
- `AUDITORIA_RESUMEN.md` - Resumen ejecutivo
- `AUDITORIA_FINAL.md` - Instrucciones finales

---

**Estado:** ✅ COMPLETADO  
**Fecha:** 2024-04-20  
**Versión:** 1.0.0
