package com.padsa.recursos.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.padsa.recursos.dto.HorasTrabajadasRequestDTO;
import com.padsa.recursos.dto.HorasTrabajadasResponseDTO;
import com.padsa.recursos.exception.ResourceNotFoundException;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import com.padsa.recursos.model.entity.HorasTrabajadasEntity;
import com.padsa.recursos.model.entity.ProyectoEntity;
import com.padsa.recursos.model.projection.HorasAgregadasProjection;
import com.padsa.recursos.repository.EmpleadoRepository;
import com.padsa.recursos.repository.HorasMesRecursoRepository;
import com.padsa.recursos.repository.HorasTrabajadasRepository;
import com.padsa.recursos.repository.ProyectoRepository;
import com.padsa.recursos.service.HorasTrabajadasService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HorasTrabajadasServiceimpl implements HorasTrabajadasService {

    private final HorasMesRecursoRepository horasMesRecursoRepository;
    private final HorasTrabajadasRepository horasTrabajadasRepository;
    private final EmpleadoRepository empleadoRepository;
    private final ProyectoRepository proyectoRepository;

    @Override
    public HorasTrabajadasResponseDTO create(HorasTrabajadasRequestDTO request) {
        return null;
    }

    @Override
    public HorasTrabajadasResponseDTO update(Long id, HorasTrabajadasRequestDTO request) {
        return null;
    }

    @Override
    public HorasTrabajadasResponseDTO findById(Long id) {
        return null;
    }

    @Override
    public List<HorasTrabajadasResponseDTO> findAll() {
        return null;
    }

    @Override
    public void delete(Long id) {

    }

    @Transactional
    public void procesarAgregacionHoras(Long empleadoId, short mes, short anio) {

        // =========================
        // 1. AGRUPACIÓN FILTRADA
        // =========================
        List<HorasAgregadasProjection> datos = horasMesRecursoRepository
                .obtenerHorasAgrupadasPorEmpleadoMes(
                        empleadoId, mes, anio);

        if (datos.isEmpty()) {
            return;
        }

        // =========================
        // 2. CACHE PROYECTOS (solo del empleado)
        // =========================
        Map<Long, ProyectoEntity> proyectos = proyectoRepository.findAllById(
                datos.stream()
                        .map(HorasAgregadasProjection::getProyectoId)
                        .toList())
                .stream().collect(Collectors.toMap(ProyectoEntity::getId, p -> p));

        // =========================
        // 3. EMPLEADO (UNO SOLO)
        // =========================
        EmpleadoEntity empleado = empleadoRepository.findById(empleadoId)
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado"));

        // =========================
        // 4. PROCESAMIENTO
        // =========================
        for (HorasAgregadasProjection item : datos) {

            Optional<HorasTrabajadasEntity> existente = horasTrabajadasRepository
                    .findByEmpleadoIdAndProyectoIdAndMesAndAnio(
                            empleadoId,
                            item.getProyectoId(),
                            mes,
                            anio);

            HorasTrabajadasEntity entity = existente.orElseGet(HorasTrabajadasEntity::new);

            ProyectoEntity proyecto = proyectos.get(item.getProyectoId());

            if (proyecto == null) {
                throw new ResourceNotFoundException("Proyecto no encontrado");
            }

            entity.setEmpleado(empleado);
            entity.setProyecto(proyecto);
            entity.setMes(mes);
            entity.setAnio(anio);
            entity.setHoras(item.getHoras());
            entity.setEstatus("A");

            LocalDate fechaFinMes = LocalDate.of(anio, mes, 1)
                    .withDayOfMonth(LocalDate.of(anio, mes, 1).lengthOfMonth());

            entity.setFecha(fechaFinMes);

            entity.setDescripcion(
                    "Total de horas trabajadas en el mes " + mes + " del año " + anio);

            if (entity.getClave() == null) {
                entity.setClave(
                        empleadoId + "-" +
                                item.getProyectoId() + "-" +
                                mes + "-" +
                                anio);
            }

            horasTrabajadasRepository.save(entity);
        }
    }

}


