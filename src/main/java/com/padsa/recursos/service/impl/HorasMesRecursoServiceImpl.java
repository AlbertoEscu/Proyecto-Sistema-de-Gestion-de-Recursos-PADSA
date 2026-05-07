package com.padsa.recursos.service.impl;

import com.padsa.recursos.dto.ExcelProcessingResultDTO;
import com.padsa.recursos.dto.HorasMesRecursoRequestDTO;
import com.padsa.recursos.dto.HorasMesRecursoResponseDTO;
import com.padsa.recursos.exception.BadRequestException;
import com.padsa.recursos.exception.ResourceNotFoundException;
import com.padsa.recursos.mapper.HorasMesRecursoMapper;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import com.padsa.recursos.model.entity.HorasMesRecursoEntity;
import com.padsa.recursos.model.entity.ProyectoEntity;
import com.padsa.recursos.repository.EmpleadoRepository;
import com.padsa.recursos.repository.HorasMesRecursoRepository;
import com.padsa.recursos.repository.HorasMesRecursoSpecification;
import com.padsa.recursos.repository.ProyectoRepository;
import com.padsa.recursos.service.ExcelReaderService;
import com.padsa.recursos.service.HorasMesRecursoService;
import jakarta.persistence.criteria.JoinType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class HorasMesRecursoServiceImpl implements HorasMesRecursoService {

    private final ReporteOrchestratorService reporteOrchestratorService;
    private final HorasTrabajadasServiceimpl horasTrabajadasServiceimpl;
    private final HorasMesRecursoRepository repository;
    private final EmpleadoRepository empleadoRepository;
    private final ProyectoRepository proyectoRepository;
    private final HorasMesRecursoMapper mapper;
    private final ExcelReaderService excelReaderService;

    @Override
    public HorasMesRecursoResponseDTO create(HorasMesRecursoRequestDTO request) {
        // Validate business rules
        if (repository.existsByClave(request.getClave())) {
            throw new BadRequestException("Clave ya existe");
        }

        // Map DTO to entity
        HorasMesRecursoEntity entity = mapper.toEntity(request);

        if (entity.getEstatus() == null) {
            entity.setEstatus("A");
        }

        // Load and set foreign key entities
        if (request.getEmpleadoId() != null) {
            EmpleadoEntity empleado = empleadoRepository.findById(request.getEmpleadoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado"));
            entity.setEmpleado(empleado);
        }

        if (request.getProyectoId() != null) {
            ProyectoEntity proyecto = proyectoRepository.findById(request.getProyectoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado"));
            entity.setProyecto(proyecto);
        }

        // Save and map back to DTO
        entity = repository.save(entity);
        return mapper.toResponseDTO(entity);
    }

    @Override
    public HorasMesRecursoResponseDTO update(Long id, HorasMesRecursoRequestDTO request) {
        // Find existing entity
        HorasMesRecursoEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("HorasMesRecurso no encontrado"));

        // Check uniqueness of clave
        if (!entity.getClave().equals(request.getClave()) && repository.existsByClave(request.getClave())) {
            throw new BadRequestException("Clave ya existe");
        }

        // Update entity fields from DTO
        mapper.updateEntityFromDTO(request, entity);

        // Update foreign key relationships
        if (request.getEmpleadoId() != null) {
            EmpleadoEntity empleado = empleadoRepository.findById(request.getEmpleadoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado"));
            entity.setEmpleado(empleado);
        }

        if (request.getProyectoId() != null) {
            ProyectoEntity proyecto = proyectoRepository.findById(request.getProyectoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado"));
            entity.setProyecto(proyecto);
        }

        // Save and return
        entity = repository.save(entity);
        return mapper.toResponseDTO(entity);
    }

    @Override
    public HorasMesRecursoResponseDTO findById(Long id) {
        HorasMesRecursoEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("HorasMesRecurso no encontrado"));
        return mapper.toResponseDTO(entity);
    }

    @Override
    public List<HorasMesRecursoResponseDTO> findAll() {
        return repository.findAll().stream()
                .filter(e -> "A".equals(e.getEstatus()))
                .map(mapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        HorasMesRecursoEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("HorasMesRecurso no encontrado"));
        entity.setEstatus("I");
        repository.save(entity);
    }

    @Override
    public List<HorasMesRecursoResponseDTO> findWithFilters(Long empleadoId, Long proyectoId, LocalDate fechaInicio,
            LocalDate fechaFin) {
        // Si no se reciben parámetros, usar el mes anterior completo
        if (empleadoId == null && proyectoId == null && fechaInicio == null && fechaFin == null) {
            LocalDate now = LocalDate.now();
            LocalDate firstDayOfCurrentMonth = now.withDayOfMonth(1);
            LocalDate lastDayOfPreviousMonth = firstDayOfCurrentMonth.minusDays(1);
            LocalDate firstDayOfPreviousMonth = lastDayOfPreviousMonth.withDayOfMonth(1);

            fechaInicio = firstDayOfPreviousMonth;
            fechaFin = lastDayOfPreviousMonth;
        }

        // Build Specification dynamically
        Specification<HorasMesRecursoEntity> spec = Specification.where(null);

        spec = spec.and(HorasMesRecursoSpecification.withFetch()); // 👈 ESTA ES LA CLAVE
        spec = spec.and(HorasMesRecursoSpecification.activo());
        spec = spec.and(HorasMesRecursoSpecification.byEmpleadoId(empleadoId));
        spec = spec.and(HorasMesRecursoSpecification.byProyectoId(proyectoId));
        spec = spec.and(HorasMesRecursoSpecification.byFechaInicio(fechaInicio));
        spec = spec.and(HorasMesRecursoSpecification.byFechaFin(fechaFin));

        List<HorasMesRecursoEntity> entities = repository.findAll(spec);
        return entities.stream()
                .map(mapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public String uploadFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BadRequestException("El archivo no puede estar vacío");
        }

        try {
            // Read Excel with enhanced processing information
            ExcelProcessingResultDTO processingResult = excelReaderService.readExcelFile(file);
            List<HorasMesRecursoEntity> entities = processingResult.getEntities();

            log.info("📊 Procesamiento de archivo: {}", processingResult.getSummary());

            // Return early if no valid records
            if (entities.isEmpty()) {
                String message = String.format(
                        "❌ Archivo '%s' sin registros válidos. Total: %d, Procesados: %d, Ignorados: %d",
                        file.getOriginalFilename(),
                        processingResult.getTotalRows(),
                        processingResult.getSuccessfulRows(),
                        processingResult.getSkippedRows()
                );
                log.warn(message);
                if (!processingResult.getErrors().isEmpty()) {
                    log.warn("Errores encontrados:");
                    processingResult.getErrors().forEach(err -> log.warn("  • {}", err));
                }
                return message;
            }

            // Validate all entities belong to the same employee
            if (entities.stream().anyMatch(e -> e.getEmpleado() == null)) {
                throw new BadRequestException("Validación fallida: Todos los registros deben tener un empleado asignado");
            }

            Long empleadoId = entities.get(0).getEmpleado().getId();
            boolean allSameEmpleado = entities.stream().allMatch(e -> e.getEmpleado().getId().equals(empleadoId));
            if (!allSameEmpleado) {
                throw new BadRequestException("Validación fallida: Todos los registros deben pertenecer al mismo empleado");
            }

            // Calculate date range
            LocalDate minFecha = entities.stream()
                    .map(HorasMesRecursoEntity::getFecha)
                    .min(LocalDate::compareTo)
                    .orElseThrow(() -> new BadRequestException("No se encontraron fechas válidas"));
            LocalDate maxFecha = entities.stream()
                    .map(HorasMesRecursoEntity::getFecha)
                    .max(LocalDate::compareTo)
                    .orElseThrow(() -> new BadRequestException("No se encontraron fechas válidas"));

            // Delete existing records for this period
            repository.deleteByEmpleadoAndFechaRange(empleadoId, minFecha, maxFecha);

            // Save all validated entities
            List<HorasMesRecursoEntity> savedEntities = repository.saveAll(entities);
            
            // Trigger orchestrator pipeline
            reporteOrchestratorService.procesarPipeline(empleadoId, minFecha, maxFecha);

            String successMessage = String.format(
                    "✅ Importación exitosa: %d registros guardados | Período: %s a %s | %s",
                    savedEntities.size(),
                    minFecha,
                    maxFecha,
                    processingResult.getSummary()
            );
            log.info(successMessage);
            return successMessage;

        } catch (IOException e) {
            log.error("❌ Error al leer archivo Excel: {}", file.getOriginalFilename(), e);
            throw new BadRequestException("Error al leer el archivo Excel: " + e.getMessage());
        }
    }

    @Override
    public String uploadMultiple(List<MultipartFile> files) {
        if (files == null || files.isEmpty()) {
            throw new BadRequestException("Debe proporcionar al menos un archivo");
        }

        int totalImported = 0;
        int totalProcessed = 0;
        int totalSkipped = 0;
        StringBuilder details = new StringBuilder();

        for (MultipartFile file : files) {
            if (file == null || file.isEmpty()) {
                details.append("\n⚠️  ").append(file != null ? file.getOriginalFilename() : "Unknown")
                        .append(": archivo vacío omitido");
                continue;
            }

            try {
                // Read Excel with enhanced processing information
                ExcelProcessingResultDTO processingResult = excelReaderService.readExcelFile(file);
                List<HorasMesRecursoEntity> entities = processingResult.getEntities();

                totalProcessed += processingResult.getTotalRows();
                totalSkipped += processingResult.getSkippedRows();

                details.append("\n📄 ").append(file.getOriginalFilename()).append(": ")
                        .append(processingResult.getSummary());

                if (entities.isEmpty()) {
                    log.warn("Archivo {} sin registros válidos", file.getOriginalFilename());
                    continue;
                }

                // Validate all entities belong to the same employee
                if (entities.stream().anyMatch(e -> e.getEmpleado() == null)) {
                    details.append(" [⚠️ Validación: registros sin empleado]");
                    log.warn("Archivo {} tiene registros sin empleado asignado", file.getOriginalFilename());
                    continue;
                }

                Long empleadoId = entities.get(0).getEmpleado().getId();
                boolean allSameEmpleado = entities.stream()
                        .allMatch(e -> e.getEmpleado().getId().equals(empleadoId));
                if (!allSameEmpleado) {
                    details.append(" [⚠️ Validación: múltiples empleados]");
                    log.warn("Archivo {} tiene registros de diferentes empleados", file.getOriginalFilename());
                    continue;
                }

                // Calculate date range
                LocalDate minFecha = entities.stream()
                        .map(HorasMesRecursoEntity::getFecha)
                        .min(LocalDate::compareTo)
                        .orElse(null);
                if (minFecha == null) {
                    details.append(" [⚠️ Validación: sin fechas válidas]");
                    log.warn("Archivo {} no tiene fechas válidas", file.getOriginalFilename());
                    continue;
                }

                LocalDate maxFecha = entities.stream()
                        .map(HorasMesRecursoEntity::getFecha)
                        .max(LocalDate::compareTo)
                        .orElse(null);

                // Delete existing records for this period
                repository.deleteByEmpleadoAndFechaRange(empleadoId, minFecha, maxFecha);

                // Save validated entities
                List<HorasMesRecursoEntity> savedEntities = repository.saveAll(entities);
                
                // Trigger orchestrator pipeline
                reporteOrchestratorService.procesarPipeline(empleadoId, minFecha, maxFecha);
                
                totalImported += savedEntities.size();
                details.append(" [✅ ").append(savedEntities.size()).append(" guardados]");
                log.info("Archivo {} importado exitosamente: {} registros", file.getOriginalFilename(), savedEntities.size());

            } catch (IOException e) {
                log.error("Error al leer archivo Excel: {}", file.getOriginalFilename(), e);
                details.append("\n❌ ").append(file.getOriginalFilename())
                        .append(": Error al leer archivo - ").append(e.getMessage());
            }
        }

        String summary = String.format(
                "✅ Importación completada:\n" +
                "   • Total procesado: %d filas\n" +
                "   • Registros guardados: %d\n" +
                "   • Registros ignorados: %d\n" +
                "   • Tasa de éxito: %.1f%%\n" +
                "Detalles por archivo:%s",
                totalProcessed,
                totalImported,
                totalSkipped,
                totalProcessed > 0 ? (100.0 * (totalProcessed - totalSkipped) / totalProcessed) : 0,
                details.toString()
        );
        log.info(summary);
        return summary;
    }
}


