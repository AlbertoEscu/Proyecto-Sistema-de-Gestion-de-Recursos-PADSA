# 🔐 Guía de Autenticación - API REST

## Configuración Completada

La autenticación JWT ha sido completamente implementada en el proyecto. Aquí se describe cómo usarla.

---

## 📝 Endpoint de Login

### POST `/api/auth/login`

**Descripción:** Autentica un usuario y devuelve un token JWT.

**Request Headers:**
```
Content-Type: application/json
```

**Request Body:**
```json
{
  "username": "admin",
  "password": "1234"
}
```

**Response (200 OK):**
```json
{
  "nombre": "Admin",
  "token": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJhZG1pbiIsInJvbCI6IkFETUluIiwiaWF0IjoxNzEzNjI4ODAwLCJleHAiOjE3MTM3MTUyMDB9...",
  "rol": "ADMIN"
}
```

**Response Errors:**
```json
{
  "timestamp": "2024-04-20T10:30:45.123456",
  "message": "Usuario no encontrado",
  "status": 400
}
```

```json
{
  "timestamp": "2024-04-20T10:30:45.123456",
  "message": "Contraseña incorrecta",
  "status": 400
}
```

---

## 🔑 Usando el Token JWT

Después de obtener el token, inclúyelo en el header `Authorization` de todas las siguientes peticiones:

### Ejemplo: GET `/api/clientes`

**Request Headers:**
```
Authorization: Bearer eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJhZG1pbiIsInJvbCI6IkFETUluIiwiaWF0IjoxNzEzNjI4ODAwLCJleHAiOjE3MTM3MTUyMDB9...
Content-Type: application/json
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "clave": "CLI-001",
    "nombre": "Cliente 1",
    ...
  }
]
```

---

## 🛡️ Seguridad Implementada

### Características

1. **Encriptación de Contraseñas:** BCryptPasswordEncoder
2. **Tokens JWT:** 
   - Algoritmo: HS512
   - Validez: 24 horas
   - Claims: username, rol, iat, exp
3. **CSRF Deshabilitado:** Para APIs REST stateless
4. **Sesiones Stateless:** No se guardan sesiones en servidor
5. **Auditoría Automática:** Registro de createdBy, updatedBy, etc.

---

## 👤 Usuario Inicial

El sistema viene con un usuario administrador predefinido:

```
Username: admin
Password: 1234
Rol: ADMIN
```

**Creado automáticamente** en el primer inicio de la aplicación.

---

## 🔧 Configuración JWT

Las propiedades se encuentran en `application-dev.yml`:

```yaml
jwt:
  secret: MiClaveSecretaMuyLargaYSeguraParaJWTPadsa2024
  expiration: 86400000  # 24 horas en milisegundos
```

---

## 📋 Rutas Protegidas y Públicas

### Públicas (Sin autenticación)
- `POST /api/auth/login` - Login
- `GET /actuator/**` - Actuator endpoints

### Protegidas (Requieren token JWT válido)
- Todas las demás rutas del API

---

## 🧪 Prueba Rápida con cURL

### 1. Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "1234"
  }'
```

### 2. Usar el Token
```bash
curl -X GET http://localhost:8080/api/clientes \
  -H "Authorization: Bearer <TOKEN_AQUI>" \
  -H "Content-Type: application/json"
```

---

## 🎯 Arquitectura de Seguridad

```
Request HTTP
    ↓
SecurityFilterChain (CSRF deshabilitado, Stateless)
    ↓
JwtAuthFilter
    ├→ Extrae token del header Authorization
    ├→ Valida token con JwtUtil
    ├→ Obtiene username y rol
    ├→ Crea UsernamePasswordAuthenticationToken
    └→ Establece en SecurityContext
    ↓
@Secured o @PreAuthorize (si está configurado)
    ↓
Controlador
    ↓
Servicio
    ↓
Repositorio
    ↓
Base de Datos
```

---

## 📊 Entidad Usuario

```
Tabla: usuarios
Campos:
├── usr_id (Long, PK)
├── usr_clave (String, unique, 50)
├── username (String, unique, 50)
├── password (String, encriptado, 255)
├── nombre (String, 150)
├── rol (String, 20) → ADMIN, USER
├── estatus (String, 1) → A (Activo), I (Inactivo)
├── created_at (LocalDateTime)
├── updated_at (LocalDateTime)
├── created_by (String, 50)
└── updated_by (String, 50)
```

---

## ⚠️ Buenas Prácticas

1. **Nunca devuelves passwords:** El mapper excluye el password en ResponseDTOs
2. **Usa HTTPS en producción:** Los tokens son sensibles
3. **Rota la clave secreta:** Cámbiala regularmente
4. **Monitorea intentos fallidos:** Implementa rate limiting si es necesario
5. **Revoca tokens si es necesario:** Implementa una blacklist si requieres
6. **Mantén tokens cortos:** 24 horas es tiempo razonable

---

## 🚀 Próximos Pasos Opcionales

- Implementar refresh tokens
- Agregar roles y permisos granulares (@Secured, @PreAuthorize)
- Implementar logout con token blacklist
- Agregar 2FA
- Configurar CORS para producción
- Rate limiting en login

---

**Última actualización:** 2024-04-20
**Estado:** ✅ Completado
