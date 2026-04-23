package com.padsa.recursos.service;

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
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class ExcelReaderService {

    private final EmpleadoRepository empleadoRepository;
    private final ProyectoRepository proyectoRepository;

    // ✅ COLUMNAS CORRECTAS (14)
    private static final int COL_PROVEEDOR = 0;
    private static final int COL_FECHA = 1;
    private static final int COL_ID_CONSULTOR = 2;
    private static final int COL_USUARIO_WINDOWS = 3;
    private static final int COL_NOMBRE_PROFESIONAL = 4;
    private static final int COL_AXITY_TRIBE = 5;
    private static final int COL_AXITY_SQUAD_LEAD = 6;
    private static final int COL_WM_TECH_LEAD = 7;
    private static final int COL_ID_JIRA = 8;
    private static final int COL_NOMBRE_PROYECTO = 9;
    private static final int COL_ACTIVIDADES = 10;
    private static final int COL_HORAS = 11;
    private static final int COL_ENTREGABLES = 12;
    private static final int COL_COMENTARIOS = 13;

    public List<HorasMesRecursoEntity> readExcelFile(MultipartFile file) throws IOException {
        List<HorasMesRecursoEntity> entities = new ArrayList<>();

        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);

            boolean isHeader = true;

            for (Row row : sheet) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                if (isRowEmpty(row)) continue;

                HorasMesRecursoEntity entity = mapRowToEntity(row);
                if (entity != null) {
                    entities.add(entity);
                }
            }
        }

        return entities;
    }

    private HorasMesRecursoEntity mapRowToEntity(Row row) {
        try {
            String empleadoClave = getCellStringValue(row, COL_ID_CONSULTOR);
            LocalDate fecha = getCellDateValue(row, COL_FECHA);

            if (empleadoClave == null || fecha == null) {
                log.debug("Skipping row {} - missing empleado/fecha", row.getRowNum());
                return null;
            }

            EmpleadoEntity empleado = empleadoRepository.findByClave(empleadoClave).orElse(null);
            if (empleado == null) {
                log.warn("Skipping row {} - empleado '{}' not found", row.getRowNum(), empleadoClave);
                return null;
            }

            String nombreProyecto = getCellStringValue(row, COL_NOMBRE_PROYECTO);
            if (nombreProyecto == null) {
                log.warn("Skipping row {} - proyecto vacío", row.getRowNum());
                return null;
            }

            ProyectoEntity proyecto = proyectoRepository
                    .findByNombreIgnoreCase(nombreProyecto.trim())
                    .orElse(null);

            if (proyecto == null) {
                log.warn("Skipping row {} - proyecto '{}' not found", row.getRowNum(), nombreProyecto);
                return null;
            }

            // 🔥 LOG CLAVE DEBUG
            log.info("Row {} -> Proyecto={}, Horas={}",
                    row.getRowNum(),
                    nombreProyecto,
                    getCellStringValue(row, COL_HORAS));

            HorasMesRecursoEntity entity = new HorasMesRecursoEntity();

            entity.setProveedor(getCellStringValue(row, COL_PROVEEDOR));
            entity.setFecha(fecha);
            entity.setEmpleado(empleado);
            entity.setUsuarioWindows(getCellStringValue(row, COL_USUARIO_WINDOWS));
            entity.setNombreProfesional(getCellStringValue(row, COL_NOMBRE_PROFESIONAL));
            entity.setAxityTribe(getCellStringValue(row, COL_AXITY_TRIBE));

            // 🔥 COLUMNAS COMBINADAS - Backward Compatibility
            String squadLead = getCellStringValue(row, COL_AXITY_SQUAD_LEAD);
            entity.setAxitySquadLead(squadLead); // New combined field
            entity.setAxitySquad(squadLead);     // Legacy field for compatibility
            entity.setLead(squadLead);           // Legacy field for compatibility

            String wmTech = getCellStringValue(row, COL_WM_TECH_LEAD);
            entity.setWmTechLead(wmTech);        // New combined field
            entity.setWm(wmTech);                // Legacy field for compatibility
            entity.setTechLead(wmTech);          // Legacy field for compatibility

            entity.setIdJira(getCellStringValue(row, COL_ID_JIRA));
            entity.setNombreProyecto(nombreProyecto);
            entity.setProyecto(proyecto);

            entity.setActividades(getCellStringValue(row, COL_ACTIVIDADES));
            entity.setHoras(getCellBigDecimalValue(row, COL_HORAS));
            entity.setEntregables(getCellStringValue(row, COL_ENTREGABLES));
            entity.setComentarios(getCellStringValue(row, COL_COMENTARIOS));

            entity.setEstatus("A");

            entity.setClave("IMPORT_" + System.currentTimeMillis() + "_" + row.getRowNum());

            return entity;

        } catch (Exception e) {
            log.error("Error mapping row {}", row.getRowNum(), e);
            return null;
        }
    }

    private String getCellStringValue(Row row, int index) {
        Cell cell = row.getCell(index);
        if (cell == null) return null;

        if (cell.getCellType() == CellType.STRING) {
            return cell.getStringCellValue().trim();
        }

        if (cell.getCellType() == CellType.NUMERIC) {
            return String.valueOf((long) cell.getNumericCellValue());
        }

        return null;
    }

    private BigDecimal getCellBigDecimalValue(Row row, int index) {
        Cell cell = row.getCell(index);
        if (cell == null) return null;

        try {
            if (cell.getCellType() == CellType.NUMERIC) {
                return BigDecimal.valueOf(cell.getNumericCellValue());
            }
            if (cell.getCellType() == CellType.STRING) {
                return new BigDecimal(cell.getStringCellValue().trim());
            }
        } catch (Exception e) {
            log.debug("Error parsing BigDecimal");
        }
        return null;
    }

    private LocalDate getCellDateValue(Row row, int index) {
        Cell cell = row.getCell(index);
        if (cell == null) return null;

        try {
            if (cell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(cell)) {
                return cell.getDateCellValue()
                        .toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate();
            }

            if (cell.getCellType() == CellType.STRING) {
                String value = cell.getStringCellValue().trim();

                // 🔥 SOPORTE FORMATO EXCEL 4/1/2026
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M/d/yyyy");
                return LocalDate.parse(value, formatter);
            }

        } catch (Exception e) {
            log.debug("Error parsing date");
        }

        return null;
    }

    private boolean isRowEmpty(Row row) {
        for (int i = 0; i < 14; i++) {
            Cell cell = row.getCell(i);
            if (cell != null && cell.getCellType() != CellType.BLANK) {
                return false;
            }
        }
        return true;
    }
}