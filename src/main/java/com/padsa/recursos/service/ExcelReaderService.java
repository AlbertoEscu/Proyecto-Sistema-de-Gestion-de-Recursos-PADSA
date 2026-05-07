package com.padsa.recursos.service;

import com.padsa.recursos.dto.ExcelProcessingResultDTO;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import com.padsa.recursos.model.entity.HorasMesRecursoEntity;
import com.padsa.recursos.model.entity.ProyectoEntity;
import com.padsa.recursos.repository.EmpleadoRepository;
import com.padsa.recursos.repository.ProyectoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class ExcelReaderService {

    private final EmpleadoRepository empleadoRepository;
    private final ProyectoRepository proyectoRepository;

    // ✅ Header names (CASE-INSENSITIVE) - EXACT NAMES FROM EXCEL
    private static final String HEADER_PROVEEDOR = "proveedor";
    private static final String HEADER_FECHA = "fecha";
    private static final String HEADER_ID_CONSULTOR = "id consultor";
    private static final String HEADER_USUARIO_WINDOWS = "usuario de windows";
    private static final String HEADER_NOMBRE_PROFESIONAL = "nombre del profesional";
    private static final String HEADER_AXITY_TRIBE = "axity tribe";
    private static final String HEADER_AXITY_SQUAD_LEAD = "axity squad lead";
    private static final String HEADER_WM_TECH_LEAD = "wm tech lead";
    private static final String HEADER_ID_JIRA = "id jira";
    private static final String HEADER_NOMBRE_PROYECTO = "nombre del proyecto";
    private static final String HEADER_ACTIVIDADES = "actividades";
    private static final String HEADER_HORAS = "horas";
    private static final String HEADER_ENTREGABLES = "entregables";
    private static final String HEADER_COMENTARIOS = "comentarios";

    // Required headers that must exist in the Excel file
    private static final Set<String> REQUIRED_HEADERS = new HashSet<>(Arrays.asList(
            HEADER_ID_CONSULTOR,
            HEADER_FECHA,
            HEADER_NOMBRE_PROYECTO,
            HEADER_HORAS
    ));

    /**
     * Read Excel file and return list of entities with processing statistics.
     * Dynamically discovers column positions by reading header row.
     * Handles moved, missing, or empty columns gracefully.
     *
     * @param file MultipartFile containing the Excel data
     * @return ExcelProcessingResultDTO with entities and detailed statistics
     * @throws IOException if file reading fails
     * @throws IllegalArgumentException if required headers are missing
     */
    public ExcelProcessingResultDTO readExcelFile(MultipartFile file) throws IOException {
        ExcelProcessingResultDTO result = ExcelProcessingResultDTO.builder()
                .processedAt(LocalDateTime.now())
                .totalRows(0)
                .successfulRows(0)
                .skippedRows(0)
                .errors(new ArrayList<>())
                .warnings(new ArrayList<>())
                .build();

        Map<String, HorasMesRecursoEntity> entities = new LinkedHashMap<>();
        Map<String, EmpleadoEntity> empleadoCache = new HashMap<>();

        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);

            if (sheet.getPhysicalNumberOfRows() < 1) {
                throw new IllegalArgumentException("Excel file is empty");
            }

            // ✅ STEP 1: Extract and validate headers
            Row headerRow = sheet.getRow(0);
            if (headerRow == null) {
                throw new IllegalArgumentException("No header row found");
            }

            Map<String, Integer> headerMap = getHeaderMap(headerRow);
            log.info("🔍 Iniciando lectura de Excel - {} columnas detectadas", headerMap.size());
            
            // Log detected headers
            for (Map.Entry<String, Integer> entry : headerMap.entrySet()) {
                log.debug("   Header '{}' -> Column Index {}", entry.getKey(), entry.getValue());
            }

            // ✅ STEP 2: Validate required headers exist
            validateRequiredHeaders(headerMap);
            log.info("✅ Headers validados - todos los campos requeridos presentes");

            // ✅ STEP 3: Process data rows (skip header row 0)
            for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
                Row row = sheet.getRow(rowIndex);
                if (row == null || isRowEmpty(row, headerMap)) {
                    continue;
                }

                result.setTotalRows(result.getTotalRows() + 1);

                HorasMesRecursoEntity entity = mapRowToEntity(row, headerMap, empleadoCache, result);
                if (entity != null) {
                    entities.put(entity.getClave(), entity);
                    result.setSuccessfulRows(result.getSuccessfulRows() + 1);
                } else {
                    result.setSkippedRows(result.getSkippedRows() + 1);
                }
            }
        }

        log.info("✅ Lectura completada - {}", result.getSummary());
        if (!result.getErrors().isEmpty()) {
            log.warn("⚠️ Se encontraron {} errores durante la lectura", result.getErrors().size());
            result.getErrors().forEach(err -> log.debug("   → {}", err));
        }

        result.getEntities().addAll(entities.values());
        return result;
    }

    /**
     * Read Excel file and return only the entity list (for backward compatibility).
     */
    public List<HorasMesRecursoEntity> readExcelFileAsListLegacy(MultipartFile file) throws IOException {
        ExcelProcessingResultDTO result = readExcelFile(file);
        return result.getEntities();
    }

    /**
     * Extract header names from the header row and build a Map of name -> column index.
     * Header names are normalized to lowercase and trimmed for case-insensitive matching.
     *
     * @param headerRow The first row containing column headers
     * @return Map of normalized header name -> column index
     */
    private Map<String, Integer> getHeaderMap(Row headerRow) {
        Map<String, Integer> headerMap = new LinkedHashMap<>();

        for (int colIndex = 0; colIndex < headerRow.getLastCellNum(); colIndex++) {
            Cell cell = headerRow.getCell(colIndex, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
            if (cell == null || cell.getCellType() == CellType.BLANK) {
                continue;
            }

            String headerName = cell.getStringCellValue().trim().toLowerCase();
            if (!headerName.isEmpty()) {
                headerMap.put(headerName, colIndex);
            }
        }

        return headerMap;
    }

    /**
     * Validate that all required headers are present in the headerMap.
     * Throws IllegalArgumentException if any required header is missing.
     *
     * @param headerMap Map of header names to column indices
     * @throws IllegalArgumentException if required header is missing
     */
    private void validateRequiredHeaders(Map<String, Integer> headerMap) {
        for (String requiredHeader : REQUIRED_HEADERS) {
            if (!headerMap.containsKey(requiredHeader)) {
                String missing = requiredHeader.replace("_", " ").toUpperCase();
                throw new IllegalArgumentException(
                        String.format("Missing required column: '%s'. Found headers: %s",
                                missing, headerMap.keySet())
                );
            }
        }
    }

    /**
     * Map a single Excel row to HorasMesRecursoEntity using dynamic header-based column lookup.
     * Uses employee cache to optimize database lookups.
     *
     * @param row The Excel row to process
     * @param headerMap Map of header names to column indices (from getHeaderMap)
     * @param empleadoCache Local cache for employee lookups (emp_clave -> EmpleadoEntity)
     * @param result Result object to track errors
     * @return HorasMesRecursoEntity if successful, null if validation fails
     */
    private HorasMesRecursoEntity mapRowToEntity(Row row, Map<String, Integer> headerMap,
                                                  Map<String, EmpleadoEntity> empleadoCache,
                                                  ExcelProcessingResultDTO result) {
        try {
            int rowNum = (int) row.getRowNum();

            // ✅ Extract values using headerMap (dynamic, not hardcoded)
            String empleadoClave = getCellStringValue(row, headerMap, HEADER_ID_CONSULTOR);
            LocalDate fecha = getCellDateValue(row, headerMap, HEADER_FECHA);

            // ✅ Validate basic required data
            if (empleadoClave == null || empleadoClave.isEmpty()) {
                String reason = "ID Consultor (emp_clave) vacío o nulo";
                log.warn("❌ Fila {}: {}", rowNum, reason);
                result.addError(rowNum, "UNKNOWN", reason);
                return null;
            }

            if (fecha == null) {
                String reason = "Fecha vacía o formato inválido";
                log.warn("❌ Fila {}: {} | empClave={}", rowNum, reason, empleadoClave);
                result.addError(rowNum, empleadoClave, reason);
                return null;
            }

            // ✅ Look up employee with caching
            EmpleadoEntity empleado;
            if (empleadoCache.containsKey(empleadoClave)) {
                empleado = empleadoCache.get(empleadoClave);
                log.debug("   ✓ Empleado {} encontrado en caché", empleadoClave);
            } else {
                empleado = empleadoRepository.findByEmpClaveActivo(empleadoClave).orElse(null);
                if (empleado == null) {
                    String reason = "Empleado NO encontrado en base de datos (activos)";
                    log.warn("❌ Fila {}: {} | empClave={}", rowNum, reason, empleadoClave);
                    result.addError(rowNum, empleadoClave, reason);
                    return null;
                }
                empleadoCache.put(empleadoClave, empleado);
                log.debug("   ✓ Empleado {} cacheado (emp_id={})", empleadoClave, empleado.getId());
            }

            // ✅ Validate project exists
            String nombreProyecto = getCellStringValue(row, headerMap, HEADER_NOMBRE_PROYECTO);
            if (nombreProyecto == null || nombreProyecto.isEmpty()) {
                String reason = "Nombre del Proyecto vacío";
                log.warn("❌ Fila {}: {} | empClave={}", rowNum, reason, empleadoClave);
                result.addError(rowNum, empleadoClave, reason);
                return null;
            }

            ProyectoEntity proyecto = proyectoRepository
                    .findByNombreIgnoreCase(nombreProyecto.trim())
                    .orElse(null);

            if (proyecto == null) {
                String reason = String.format("Proyecto NO encontrado en BD: '%s'", nombreProyecto);
                log.warn("❌ Fila {}: {} | empClave={}", rowNum, reason, empleadoClave);
                result.addError(rowNum, empleadoClave, reason);
                return null;
            }

            // ✅ Validate horas is numeric
            BigDecimal horas = getCellBigDecimalValue(row, headerMap, HEADER_HORAS);
            if (horas == null || horas.compareTo(BigDecimal.ZERO) <= 0) {
                String reason = "Horas debe ser un número mayor a 0";
                log.warn("❌ Fila {}: {} | empClave={}", rowNum, reason, empleadoClave);
                result.addError(rowNum, empleadoClave, reason);
                return null;
            }

            // ✅ Log successful row processing
            log.debug("📝 Fila {} -> Proyecto={}, Horas={}, Empleado={}", 
                    rowNum, nombreProyecto, horas, empleadoClave);

            // ✅ Build entity with all validated data
            HorasMesRecursoEntity entity = new HorasMesRecursoEntity();

            entity.setProveedor(getCellStringValue(row, headerMap, HEADER_PROVEEDOR));
            entity.setFecha(fecha);
            entity.setEmpleado(empleado);
            entity.setUsuarioWindows(getCellStringValue(row, headerMap, HEADER_USUARIO_WINDOWS));
            entity.setNombreProfesional(getCellStringValue(row, headerMap, HEADER_NOMBRE_PROFESIONAL));
            entity.setAxityTribe(getCellStringValue(row, headerMap, HEADER_AXITY_TRIBE));

            // 🔥 Combined fields - Backward Compatibility
            String squadLead = getCellStringValue(row, headerMap, HEADER_AXITY_SQUAD_LEAD);
            entity.setAxitySquadLead(squadLead);
            entity.setAxitySquad(squadLead);
            entity.setLead(squadLead);

            String wmTech = getCellStringValue(row, headerMap, HEADER_WM_TECH_LEAD);
            entity.setWmTechLead(wmTech);
            entity.setWm(wmTech);
            entity.setTechLead(wmTech);

            entity.setIdJira(getCellStringValue(row, headerMap, HEADER_ID_JIRA));
            entity.setNombreProyecto(nombreProyecto);
            entity.setProyecto(proyecto);
            entity.setActividades(getCellStringValue(row, headerMap, HEADER_ACTIVIDADES));
            entity.setHoras(horas);
            entity.setEntregables(getCellStringValue(row, headerMap, HEADER_ENTREGABLES));
            entity.setComentarios(getCellStringValue(row, headerMap, HEADER_COMENTARIOS));

            entity.setEstatus("A");
            entity.setClave("IMPORT_" + System.currentTimeMillis() + "_" + rowNum);

            log.info("✅ Fila {} procesada exitosamente | empleado={}, proyecto={}, horas={}",
                    rowNum, empleadoClave, nombreProyecto, horas);

            return entity;

        } catch (Exception e) {
            log.error("❌ Error procesando fila {}: {}", row.getRowNum(), e.getMessage());
            result.addError((int) row.getRowNum(), "ERROR", 
                    "Excepción durante mapeo: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get string value from a cell by header name (column-name based lookup).
     * Uses Row.MissingCellPolicy.CREATE_NULL_AS_BLANK to avoid NullPointerException.
     *
     * @param row The Excel row
     * @param headerMap Map of header names to column indices
     * @param headerName The header name (in lowercase)
     * @return Trimmed string value or null if cell is empty/missing
     */
    private String getCellStringValue(Row row, Map<String, Integer> headerMap, String headerName) {
        if (!headerMap.containsKey(headerName)) {
            log.trace("Header '{}' not found in Excel", headerName);
            return null;
        }

        int colIndex = headerMap.get(headerName);
        Cell cell = row.getCell(colIndex, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
        
        if (cell == null || cell.getCellType() == CellType.BLANK) {
            return null;
        }

        try {
            if (cell.getCellType() == CellType.STRING) {
                String value = cell.getStringCellValue().trim();
                return value.isEmpty() ? null : value;
            }

            if (cell.getCellType() == CellType.NUMERIC) {
                return String.valueOf((long) cell.getNumericCellValue());
            }
        } catch (Exception e) {
            log.debug("Error reading string from column '{}': {}", headerName, e.getMessage());
        }

        return null;
    }

    /**
     * Get BigDecimal value from a cell by header name.
     * Handles both NUMERIC and STRING cells.
     * Uses Row.MissingCellPolicy.CREATE_NULL_AS_BLANK to avoid NullPointerException.
     *
     * @param row The Excel row
     * @param headerMap Map of header names to column indices
     * @param headerName The header name (in lowercase)
     * @return BigDecimal value or null if cell is empty/invalid
     */
    private BigDecimal getCellBigDecimalValue(Row row, Map<String, Integer> headerMap, String headerName) {
        if (!headerMap.containsKey(headerName)) {
            log.trace("Header '{}' not found in Excel", headerName);
            return null;
        }

        int colIndex = headerMap.get(headerName);
        Cell cell = row.getCell(colIndex, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
        
        if (cell == null || cell.getCellType() == CellType.BLANK) {
            return null;
        }

        try {
            if (cell.getCellType() == CellType.NUMERIC) {
                return BigDecimal.valueOf(cell.getNumericCellValue());
            }
            if (cell.getCellType() == CellType.STRING) {
                String value = cell.getStringCellValue().trim();
                if (!value.isEmpty()) {
                    return new BigDecimal(value);
                }
            }
        } catch (Exception e) {
            log.debug("Error reading BigDecimal from column '{}': {}", headerName, e.getMessage());
        }

        return null;
    }

    /**
     * Get LocalDate value from a cell by header name.
     * Supports both Excel DATE format and STRING format (M/d/yyyy).
     * Uses Row.MissingCellPolicy.CREATE_NULL_AS_BLANK to avoid NullPointerException.
     *
     * @param row The Excel row
     * @param headerMap Map of header names to column indices
     * @param headerName The header name (in lowercase)
     * @return LocalDate value or null if cell is empty/invalid
     */
    private LocalDate getCellDateValue(Row row, Map<String, Integer> headerMap, String headerName) {
        if (!headerMap.containsKey(headerName)) {
            log.trace("Header '{}' not found in Excel", headerName);
            return null;
        }

        int colIndex = headerMap.get(headerName);
        Cell cell = row.getCell(colIndex, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
        
        if (cell == null || cell.getCellType() == CellType.BLANK) {
            return null;
        }

        try {
            // Try numeric date format first (Excel native)
            if (cell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(cell)) {
                return cell.getDateCellValue()
                        .toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate();
            }

            // Fall back to string parsing (M/d/yyyy format)
            if (cell.getCellType() == CellType.STRING) {
                String value = cell.getStringCellValue().trim();
                if (!value.isEmpty()) {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M/d/yyyy");
                    return LocalDate.parse(value, formatter);
                }
            }
        } catch (Exception e) {
            log.debug("Error reading date from column '{}': {}", headerName, e.getMessage());
        }

        return null;
    }

    /**
     * Check if a row is completely empty by checking all columns in the headerMap.
     * A row is considered empty if all mapped columns are blank.
     *
     * @param row The Excel row to check
     * @param headerMap Map of header names to column indices
     * @return true if all columns in headerMap are blank/missing, false otherwise
     */
    private boolean isRowEmpty(Row row, Map<String, Integer> headerMap) {
        if (row == null || headerMap.isEmpty()) {
            return true;
        }

        for (Integer colIndex : headerMap.values()) {
            Cell cell = row.getCell(colIndex, Row.MissingCellPolicy.RETURN_NULL_AND_BLANK);
            if (cell != null && cell.getCellType() != CellType.BLANK) {
                return false;
            }
        }
        return true;
    }
}
