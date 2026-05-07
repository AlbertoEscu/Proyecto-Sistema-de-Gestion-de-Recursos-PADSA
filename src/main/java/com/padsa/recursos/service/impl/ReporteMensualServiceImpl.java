package com.padsa.recursos.service.impl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.padsa.recursos.dto.ReporteMensualRequestDTO;
import com.padsa.recursos.dto.ReporteMensualResponseDTO;
import com.padsa.recursos.exception.ResourceNotFoundException;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import com.padsa.recursos.model.entity.HorasTrabajadasEntity;
import com.padsa.recursos.model.entity.ProyectoEntity;
import com.padsa.recursos.model.entity.ReporteMensualEntity;
import com.padsa.recursos.model.entity.TarifaEntity;
import com.padsa.recursos.repository.CompaniaRepository;
import com.padsa.recursos.repository.EmpleadoRepository;
import com.padsa.recursos.repository.HorasMesRecursoRepository;
import com.padsa.recursos.repository.HorasTrabajadasRepository;
import com.padsa.recursos.repository.ProyectoRepository;
import com.padsa.recursos.repository.ReporteMensualRepository;
import com.padsa.recursos.repository.TarifaRepository;
import com.padsa.recursos.service.ReporteMensualService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReporteMensualServiceImpl implements ReporteMensualService {

    private final ReporteMensualRepository reporteRepository;
    private final HorasMesRecursoRepository horasRepository;
    private final TarifaRepository tarifaRepository;
    private final HorasTrabajadasRepository horasTrabajadasRepository;

    @Transactional
    public void generarReporteMensualMesAnterior() {

        // =========================
        // 1. CALCULAR MES ANTERIOR
        // =========================
        LocalDate now = LocalDate.now();

        LocalDate mesAnteriorDate = now.minusMonths(1);

        short mes = (short) mesAnteriorDate.getMonthValue();
        short anio = (short) mesAnteriorDate.getYear();

        // =========================
        // 2. TRAER SOLO DATOS DEL MES
        // =========================
        List<HorasTrabajadasEntity> horas = horasTrabajadasRepository.findByMesAndAnio(mes, anio);

        if (horas.isEmpty()) {
            return; // nada que procesar
        }

        // =========================
        // 3. PRE-CARGA TARIFAS (EVITA N+1)
        // =========================
        Map<String, TarifaEntity> tarifas = tarifaRepository.findAll()
                .stream()
                .collect(Collectors.toMap(
                        t -> t.getEmpleado().getId() + "-" + t.getProyecto().getId(),
                        Function.identity()));

        // =========================
        // 4. PROCESAMIENTO
        // =========================
        for (HorasTrabajadasEntity h : horas) {

            Long empleadoId = h.getEmpleado().getId();
            Long proyectoId = h.getProyecto().getId();

            String key = empleadoId + "-" + proyectoId;

            TarifaEntity tarifa = tarifas.get(key);

            if (tarifa == null) {
                throw new ResourceNotFoundException(
                        "Tarifa no encontrada para empleado " + empleadoId +
                                " proyecto " + proyectoId);
            }

            // =========================
            // UPSERT REPORTE
            // =========================
            ReporteMensualEntity rep = reporteRepository
                    .findByEmpleado_IdAndProyecto_IdAndMesAndAnio(
                            empleadoId, proyectoId, mes, anio)
                    .orElseGet(ReporteMensualEntity::new);

            EmpleadoEntity emp = h.getEmpleado();
            ProyectoEntity proy = h.getProyecto();

            BigDecimal horasTrabajadas = h.getHoras();
            BigDecimal tarifaHora = tarifa.getTarifaHora();
            BigDecimal montoTotal = tarifaHora.multiply(horasTrabajadas);

            // =========================
            // RELACIONES
            // =========================
            rep.setEmpleado(emp);
            rep.setProyecto(proy);

            // =========================
            // PERIODO
            // =========================
            rep.setMes(mes);
            rep.setAnio(anio);
            rep.setFecha(h.getFecha());

            // =========================
            // EMPLEADO
            // =========================
            rep.setNombreEmpleado(emp.getNombreCompleto());
            rep.setRfc(emp.getRfc());
            rep.setEmail(emp.getEmail());

            // =========================
            // PROYECTO
            // =========================
            rep.setProyectoNombre(proy.getNombre());
            rep.setJiraId(proy.getJiraId());

            // =========================
            // COMPAÑÍA
            // =========================
            rep.setCompaniaId(emp.getCompania().getId());
            rep.setCompania(emp.getCompania().getNombre());

            // =========================
            // HORAS Y COSTO
            // =========================
            rep.setHorasTrabajadas(horasTrabajadas);
            rep.setTarifaHora(tarifaHora);
            rep.setMontoTotal(montoTotal);

            String clave = emp.getId()
                    + "-" + proy.getId()
                    + "-" + mes
                    + "-" + anio;

            rep.setClave(clave);

            // =========================
            // REFERENCIAS
            // =========================
            rep.setHorId(h.getId());

            rep.setDescripcion("Reporte mensual generado automáticamente (mes anterior)");

            reporteRepository.save(rep);
        }
    }

    @Override
    public ReporteMensualResponseDTO create(ReporteMensualRequestDTO request) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'create'");
    }

    @Override
    public ReporteMensualResponseDTO update(Long id, ReporteMensualRequestDTO request) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public ReporteMensualResponseDTO findById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public void delete(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    @Override
    public List<ReporteMensualResponseDTO> findAll(Long proyectoId,
            LocalDate fechaInicio,
            LocalDate fechaFin) {

        List<ReporteMensualEntity> data = reporteRepository.findByFilters(proyectoId, fechaInicio, fechaFin);

        return data.stream()
                .map(this::mapToDTO)
                .toList();
    }

private ReporteMensualResponseDTO mapToDTO(ReporteMensualEntity e) {

    ReporteMensualResponseDTO dto = new ReporteMensualResponseDTO();

    // ============ IDENTIDAD ============
    dto.setId(e.getId());
    dto.setClave(e.getClave());
    dto.setEstatus(e.getEstatus());

    // ============ EMPLEADO ============
    if (e.getEmpleado() != null) {
        dto.setEmpleadoId(e.getEmpleado().getId());
        dto.setNombreEmpleado(e.getNombreEmpleado());
        dto.setRfc(e.getRfc());
        dto.setEmail(e.getEmail());
    }

    // ============ PROYECTO ============
    if (e.getProyecto() != null) {
        dto.setProyectoId(e.getProyecto().getId());
        dto.setProyectoNombre(e.getProyectoNombre());
        dto.setJiraId(e.getJiraId());
    }

    // ============ FECHA ============
    dto.setFecha(e.getFecha());
    dto.setMes(e.getMes());
    dto.setAnio(e.getAnio());

    // ============ COMPAÑÍA ============
    dto.setCompaniaId(e.getCompaniaId());
    dto.setCompania(e.getCompania());

    // ============ HORAS Y COSTOS ============
    dto.setHorasTrabajadas(e.getHorasTrabajadas());
    dto.setTarifaHora(e.getTarifaHora());
    dto.setMontoTotal(e.getMontoTotal());

    // ============ REFERENCIA ============
    dto.setHorId(e.getHorId());
    dto.setDescripcion(e.getDescripcion());

    // ============ AUDITORÍA ============
    dto.setCreatedAt(e.getCreatedAt());
    dto.setUpdatedAt(e.getUpdatedAt());
    dto.setCreatedBy(e.getCreatedBy());
    dto.setUpdatedBy(e.getUpdatedBy());

    return dto;
}

@Override
public List<ReporteMensualResponseDTO> findAll() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'findAll'");
}
}


