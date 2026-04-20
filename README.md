# Proyecto Sistema de Gestión de Recursos PADSA

## Descripción
Sistema de gestión de recursos humanos desarrollado con Spring Boot 3.x, Java 17 y PostgreSQL con autenticación JWT.

## Tecnologías
- Java 17
- Spring Boot 3.2.0
- Spring Security
- JWT (JSON Web Tokens)
- PostgreSQL
- Maven
- Lombok
- MapStruct

## Configuración de Base de Datos
Asegúrate de tener PostgreSQL corriendo y crear la base de datos `devdb`.

Configuración en `application-dev.yml`:
- URL: jdbc:postgresql://localhost:5432/devdb
- Usuario: devuser
- Password: devpass

## Construcción y Ejecución
1. Clonar el proyecto
2. Ejecutar `mvn clean install`
3. Ejecutar `mvn spring-boot:run` o ejecutar la clase `RecursosApplication`

El servidor estará disponible en: `http://localhost:8080/api`

## Autenticación JWT

El sistema implementa autenticación JWT para todos los endpoints protegidos.

### Login
```bash
POST /api/auth/login
```

**Credentials iniciales:**
- Username: `admin`
- Password: `1234`

**Response:**
```json
{
  "nombre": "Admin",
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "rol": "ADMIN"
}
```

### Usando el Token
Incluye el token en el header de Authorization:
```
Authorization: Bearer <token>
```

Para más detalles, ver [AUTENTICACION_GUIA.md](AUTENTICACION_GUIA.md)

## Autenticación JWT

### Credenciales Iniciales
- **Username:** admin
- **Password:** 1234

### Flujo de Autenticación

#### 1. Login
**POST** `/auth/login`

```json
{
  "username": "admin",
  "password": "1234"
}
```

**Response:**
```json
{
  "nombre": "Admin",
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "rol": "ADMIN"
}
```

#### 2. Usar Token en Requests
Todos los endpoints (excepto `/auth/login`) requieren el token JWT en el header:

```
Authorization: Bearer eyJhbGciOiJIUzUxMiJ9...
```

Ejemplo con curl:
```bash
curl -H "Authorization: Bearer TOKEN" http://localhost:8080/api/clientes
```

### Configuración JWT
- **Secret Key:** Configurado en `application.yml`
- **Expiration:** 1 día (86400000 ms)

## Endpoints API

### Autenticación
- `POST /auth/login` - Login y obtener token

### Clientes
- `POST /api/clientes` - Crear cliente (requiere autenticación)
- `PUT /api/clientes/{id}` - Actualizar cliente
- `GET /api/clientes/{id}` - Obtener cliente
- `GET /api/clientes` - Listar clientes
- `DELETE /api/clientes/{id}` - Eliminar cliente (soft delete)

### Compañías
- `POST /api/companias` - Crear compañía
- `PUT /api/companias/{id}` - Actualizar compañía
- `GET /api/companias/{id}` - Obtener compañía
- `GET /api/companias` - Listar compañías
- `DELETE /api/companias/{id}` - Eliminar compañía

### Perfiles
- `POST /api/perfiles` - Crear perfil
- `PUT /api/perfiles/{id}` - Actualizar perfil
- `GET /api/perfiles/{id}` - Obtener perfil
- `GET /api/perfiles` - Listar perfiles
- `DELETE /api/perfiles/{id}` - Eliminar perfil

## Arquitectura
- **Controller:** Capas de control REST
- **Service:** Interfaz + implementación de lógica de negocio
- **Repository:** Acceso a datos con JPA
- **Entity:** Modelos de dominio
- **DTO:** Transfer Objects (Request/Response)
- **Mapper:** Conversión entity ↔ DTO con MapStruct
- **Exception:** Manejo centralizado de errores
- **Config:** Configuración de Spring Security, JWT, Auditoría
- **Security:** Filtros JWT y configuración de seguridad

## Características de Seguridad
- Autenticación con JWT
- Contraseñas encriptadas con BCrypt
- Validación de tokens en cada request
- Control de acceso basado en roles (ADMIN/USER)
- Soft delete de registros
- Auditoría automática (createdBy, updatedBy)

## Estructura de Carpetas
```
src/main/java/com/padsa/recursos/
├── controller/          # Controladores REST
├── service/            # Interfaces de servicios
├── service/impl/       # Implementaciones de servicios
├── repository/         # Repositorios JPA
├── model/
│   ├── entity/        # Entidades JPA
│   └── audit/         # Clases de auditoría
├── dto/               # DTOs de Request/Response
├── mapper/            # Mappers MapStruct
├── exception/         # Excepciones personalizadas
├── security/          # Configuración JWT y seguridad
└── config/            # Configuración general
```

## Base de Datos
- 13 entidades principales (clientes, empleados, proyectos, etc.)
- Campos de auditoría en todas las entidades
- Relaciones ManyToOne con FetchType.LAZY
- Índices para optimización de consultas

## Próximas Mejoras
- Tests unitarios e integración
- Documentación con Swagger
- Paginación en listados
- Filtros avanzados
- Exportación de reportes
