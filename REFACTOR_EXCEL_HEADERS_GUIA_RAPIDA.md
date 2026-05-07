# ⚡ GUÍA RÁPIDA: Refactorización ExcelReaderService por Headers

## 🎯 Cambio Principal

```java
// ❌ ANTES: Índices Hardcodeados
private static final int COL_ID_CONSULTOR = 2;
String empleadoClave = getCellStringValue(row, COL_ID_CONSULTOR);

// ✅ AHORA: Headers Dinámicos
Map<String, Integer> headerMap = getHeaderMap(headerRow);
String empleadoClave = getCellStringValue(row, headerMap, HEADER_ID_CONSULTOR);
```

---

## 📋 Headers Requeridos (EXACTOS)

```
"Proveedor"
"Fecha"
"ID Consultor"                ← Clave para buscar empleado
"Usuario de Windows"
"Nombre del profesional"
"Axity Tribe"
"Axity Squad Lead"
"WM Tech Lead"
"ID Jira"
"Nombre del proyecto"         ← Para buscar proyecto
"Actividades"
"Horas"                        ← Debe ser > 0
"Entregables"
"Comentarios"
```

**Los 4 obligatorios:**
1. `ID Consultor` (emp_clave)
2. `Fecha`
3. `Nombre del proyecto`
4. `Horas`

---

## 🔧 Métodos Nuevos

### `getHeaderMap(Row headerRow)`
Lee headers y retorna: `Map<String, Integer>`

```
Input: Fila 0 (headers)
Output: {
  "proveedor" -> 0,
  "fecha" -> 1,
  "id consultor" -> 2,
  ...
}
```

### `validateRequiredHeaders(Map<String, Integer> headerMap)`
Valida que existan todos los campos requeridos.

```
Si falta: IllegalArgumentException
"Missing required column: 'ID CONSULTOR'"
```

---

## 🛡️ Protecciones Implementadas

| Protección | Implementación |
|-----------|---|
| **NullPointerException** | `Row.MissingCellPolicy.CREATE_NULL_AS_BLANK` |
| **Header faltante** | `validateRequiredHeaders()` + throw Exception |
| **Columnas vacías** | Ignoradas automáticamente |
| **Columnas movidas** | Funciona dinámicamente |
| **Datos inválidos** | Skip fila + log WARN + error en DTO |

---

## 📊 Logs en Acción

### Inicio
```
🔍 Iniciando lectura de Excel - 14 columnas detectadas
   Header 'proveedor' -> Column Index 0
   Header 'fecha' -> Column Index 1
   Header 'id consultor' -> Column Index 2
   ...
✅ Headers validados - todos los campos requeridos presentes
```

### Fila Exitosa
```
📝 Fila 2 -> Proyecto=PROYECTO-A, Horas=8.00, Empleado=AITISA-EUFJ-0047
✅ Fila 2 procesada exitosamente | empleado=AITISA-EUFJ-0047, proyecto=PROYECTO-A, horas=8.00
```

### Fila Fallida
```
❌ Fila 3: Empleado NO encontrado en base de datos (activos) | empClave=INVALID-1234
```

---

## 🧪 Casos Cubiertos

✅ Columnas en diferente orden  
✅ Columnas vacías intermedias  
✅ Header case-insensitive (FECHA, fecha, Fecha = igual)  
✅ Excel con espacios en headers  
✅ Celdas con diferentes tipos (NUMERIC, STRING, DATE)  
✅ Diferente cantidad de columnas (flexible)  

---

## ⚠️ Excepciones

| Caso | Excepción | Mensaje |
|------|---|---|
| Header requerido falta | `IllegalArgumentException` | `Missing required column: 'XYZ'` |
| Archivo vacío | `IllegalArgumentException` | `Excel file is empty` |
| Sin header row | `IllegalArgumentException` | `No header row found` |
| IO error | `IOException` | De Apache POI |

---

## 🚀 Flujo Completo

```
1. readExcelFile(file)
   ├─ Abrir workbook
   ├─ getHeaderMap(row0)
   │  └─ Construir: Map<String, Integer>
   ├─ validateRequiredHeaders(headerMap)
   │  └─ Throw si falta alguno
   └─ Para cada fila (excepto row0):
      ├─ mapRowToEntity(row, headerMap, cache, result)
      │  ├─ getCellStringValue(row, headerMap, "id consultor")
      │  ├─ getCellDateValue(row, headerMap, "fecha")
      │  ├─ getCellBigDecimalValue(row, headerMap, "horas")
      │  ├─ Validar empleado existe
      │  ├─ Validar proyecto existe
      │  └─ Crear entity
      └─ Acumular en ExcelProcessingResultDTO

2. Retornar ExcelProcessingResultDTO
   ├─ entities: List<HorasMesRecursoEntity>
   ├─ totalRows: cantidad
   ├─ successfulRows: procesadas OK
   ├─ skippedRows: con error
   ├─ errors: List<ExcelRowErrorDTO>
   └─ summary: "50 total | 45 exitosos (90%) | 5 ignorados"
```

---

## 💡 Beneficios

| Antes | Después |
|------|---------|
| Frágil ante cambios | Robusto ante cualquier orden |
| Índices hardcodeados | Headers dinámicos |
| Posibles NPE | Protegido |
| No valida headers | Valida obligatorios |
| Logs insuficientes | Logs detallados |

---

## 🔍 Debugging

Si Excel falla:
1. Mira primer log: `🔍 Iniciando lectura...` → verifica headers encontrados
2. Si falta header: excepción clara + lista de headers presentes
3. Si fila falla: `❌ Fila X: razón | empClave=XXX`
4. Mensaje de error incluye contexto completo

---

## ✅ No hay Hardcodes

```java
// ❌ NUNCA VERÁS:
row.getCell(2)
row.getCell(COL_FECHA)
isRowEmpty(row)  // sin headerMap

// ✅ SIEMPRE VERÁS:
row.getCell(headerMap.get(HEADER_FECHA), Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
getCellDateValue(row, headerMap, HEADER_FECHA)
isRowEmpty(row, headerMap)  // con headerMap
```

---

## 📁 Archivos Modificados

- **ExcelReaderService.java**
  - Removidos: ~50 líneas (índices)
  - Agregados: ~200 líneas (métodos dinámicos)
  - Neto: ~150 líneas de mejora

---

**Resumen:** Refactorización completa de lectura estática a dinámica por headers. ✅ Sin errores de compilación.
