package com.padsa.recursos.service.impl;

import com.padsa.recursos.dto.PaymentRequestDTO;
import com.padsa.recursos.dto.PaymentResponseDTO;
import com.padsa.recursos.exception.BadRequestException;
import com.padsa.recursos.exception.ResourceNotFoundException;
import com.padsa.recursos.mapper.PaymentMapper;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import com.padsa.recursos.model.entity.PaymentEntity;
import com.padsa.recursos.model.entity.ProyectoEntity;
import com.padsa.recursos.model.entity.TarifaEntity;
import com.padsa.recursos.model.enums.PaymentStatus;
import com.padsa.recursos.model.projection.HorasAgregadasProjection;
import com.padsa.recursos.repository.EmpleadoRepository;
import com.padsa.recursos.repository.HorasMesRecursoRepository;
import com.padsa.recursos.repository.PaymentRepository;
import com.padsa.recursos.repository.PaymentSpecification;
import com.padsa.recursos.repository.ProyectoRepository;
import com.padsa.recursos.repository.TarifaRepository;
import com.padsa.recursos.service.PaymentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository repository;
    private final HorasMesRecursoRepository horasMesRecursoRepository;
    private final TarifaRepository tarifaRepository;
    private final EmpleadoRepository empleadoRepository;
    private final ProyectoRepository proyectoRepository;
    private final PaymentMapper mapper;

    @Override
    public PaymentResponseDTO create(PaymentRequestDTO request) {
        if (repository.existsByClave(request.getClave())) {
            throw new BadRequestException("Clave ya existe");
        }

        PaymentEntity entity = mapper.toEntity(request);

        EmpleadoEntity empleado = empleadoRepository.findById(request.getEmpleadoId())
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado"));
        entity.setEmpleado(empleado);

        ProyectoEntity proyecto = proyectoRepository.findById(request.getProyectoId())
                .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado"));
        entity.setProyecto(proyecto);

        validarUnicidadEmpleadoProyectoMesAnio(entity, null);

        if (entity.getStatus() == null) {
            entity.setStatus(PaymentStatus.POR_PAGAR);
        }

        if (entity.getDescuento() == null) {
            entity.setDescuento(BigDecimal.ZERO);
        }

        if (entity.getMontoFinal() == null) {
            entity.setMontoFinal(computarMontoFinal(entity));
        }

        if (entity.getEstatus() == null) {
            entity.setEstatus("A");
        }

        entity = repository.save(entity);
        return repository.findByIdWithRelations(entity.getId())
                .map(mapper::toResponseDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Payment no encontrado tras crear"));
    }

    @Override
    public PaymentResponseDTO update(Long id, PaymentRequestDTO request) {
        PaymentEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment no encontrado"));

        if (!entity.getClave().equals(request.getClave()) && repository.existsByClave(request.getClave())) {
            throw new BadRequestException("Clave ya existe");
        }

        mapper.updateEntityFromDTO(request, entity);

        EmpleadoEntity empleado = empleadoRepository.findById(request.getEmpleadoId())
                .orElseThrow(() -> new ResourceNotFoundException("Empleado no encontrado"));
        entity.setEmpleado(empleado);

        ProyectoEntity proyecto = proyectoRepository.findById(request.getProyectoId())
                .orElseThrow(() -> new ResourceNotFoundException("Proyecto no encontrado"));
        entity.setProyecto(proyecto);

        validarUnicidadEmpleadoProyectoMesAnio(entity, id);

        if (entity.getStatus() == null) {
            entity.setStatus(PaymentStatus.POR_PAGAR);
        }

        if (entity.getDescuento() == null) {
            entity.setDescuento(BigDecimal.ZERO);
        }

        entity.setMontoFinal(computarMontoFinal(entity));

        entity = repository.save(entity);
        return repository.findByIdWithRelations(entity.getId())
                .map(mapper::toResponseDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Payment no encontrado tras actualizar"));
    }

    @Override
    public PaymentResponseDTO findById(Long id) {
        PaymentEntity entity = repository.findByIdWithRelations(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment no encontrado"));
        return mapper.toResponseDTO(entity);
    }

    @Override
    public List<PaymentResponseDTO> findAll() {
        return repository.findAllActiveWithRelations()
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    @Override
    public List<PaymentResponseDTO> findWithFilters(Long empleadoId, Short mes, Short anio, PaymentStatus status) {
        Specification<PaymentEntity> spec = Specification.where(null);
        spec = spec.and(PaymentSpecification.withFetch());
        spec = spec.and(PaymentSpecification.activo());
        spec = spec.and(PaymentSpecification.byEmpleadoId(empleadoId));
        spec = spec.and(PaymentSpecification.byMes(mes));
        spec = spec.and(PaymentSpecification.byAnio(anio));
        spec = spec.and(PaymentSpecification.byStatus(status));

        return repository.findAll(spec)
                .stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    @Override
    public void delete(Long id) {
        PaymentEntity entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment no encontrado"));
        entity.setEstatus("I");
        repository.save(entity);
    }

    @Override
    @Transactional
    public List<PaymentResponseDTO> calculateCurrentMonth() {
        LocalDate now = LocalDate.now();
        Short mes = (short) now.getMonthValue();
        Short anio = (short) now.getYear();

        List<HorasAgregadasProjection> horasAgrupadas = horasMesRecursoRepository.obtenerHorasAgrupadasPorMes(mes, anio);
        if (horasAgrupadas.isEmpty()) {
            return List.of();
        }

        Map<Long, EmpleadoEntity> empleados = empleadoRepository.findAllById(
                        horasAgrupadas.stream()
                                .map(HorasAgregadasProjection::getEmpleadoId)
                                .distinct()
                                .toList())
                .stream().collect(Collectors.toMap(EmpleadoEntity::getId, e -> e));

        Map<Long, ProyectoEntity> proyectos = proyectoRepository.findAllById(
                        horasAgrupadas.stream()
                                .map(HorasAgregadasProjection::getProyectoId)
                                .distinct()
                                .toList())
                .stream().collect(Collectors.toMap(ProyectoEntity::getId, p -> p));

        List<PaymentEntity> savedPayments = horasAgrupadas.stream()
                .map(item -> {
                    EmpleadoEntity empleado = empleados.get(item.getEmpleadoId());
                    if (empleado == null) {
                        throw new ResourceNotFoundException("Empleado no encontrado");
                    }

                    ProyectoEntity proyecto = proyectos.get(item.getProyectoId());
                    if (proyecto == null) {
                        throw new ResourceNotFoundException("Proyecto no encontrado");
                    }

                    TarifaEntity tarifa = tarifaRepository.findByEmpleado_IdAndProyecto_Id(empleado.getId(), proyecto.getId())
                            .orElseThrow(() -> new ResourceNotFoundException("Tarifa no encontrada para empleado/proyecto"));

                    PaymentEntity entity = repository.findByEmpleado_IdAndProyecto_IdAndMesAndAnio(
                                    empleado.getId(), proyecto.getId(), mes, anio)
                            .orElseGet(PaymentEntity::new);

                    entity.setEmpleado(empleado);
                    entity.setProyecto(proyecto);
                    entity.setMes(mes);
                    entity.setAnio(anio);
                    entity.setHorasTrabajadas(item.getHoras());
                    entity.setTarifaHora(tarifa.getTarifaHora());
                    entity.setDescuento(entity.getDescuento() == null ? BigDecimal.ZERO : entity.getDescuento());
                    entity.setTarifaAplicada(tarifa.getTarifaHora() != null ? tarifa.getTarifaHora().toPlainString() : null);
                    entity.setMontoFinal(computarMontoFinal(entity));

                    if (entity.getStatus() == null) {
                        entity.setStatus(PaymentStatus.POR_PAGAR);
                    }
                    if (entity.getEstatus() == null) {
                        entity.setEstatus("A");
                    }
                    if (entity.getClave() == null) {
                        entity.setClave(empleado.getId() + "-" + proyecto.getId() + "-" + mes + "-" + anio);
                    }

                    validarUnicidadEmpleadoProyectoMesAnio(entity, entity.getId());
                    return repository.save(entity);
                })
                .toList();

        return savedPayments.stream()
                .map(mapper::toResponseDTO)
                .toList();
    }

    private void validarUnicidadEmpleadoProyectoMesAnio(PaymentEntity entity, Long currentId) {
        repository.findByEmpleado_IdAndProyecto_IdAndMesAndAnio(
                        entity.getEmpleado().getId(),
                        entity.getProyecto().getId(),
                        entity.getMes(),
                        entity.getAnio())
                .filter(existing -> !Objects.equals(existing.getId(), currentId))
                .ifPresent(existing -> {
                    throw new BadRequestException("Ya existe un payment para el mismo empleado, proyecto, mes y año");
                });
    }

    private BigDecimal computarMontoFinal(PaymentEntity entity) {
        BigDecimal horas = entity.getHorasTrabajadas() == null ? BigDecimal.ZERO : entity.getHorasTrabajadas();
        BigDecimal tarifa = entity.getTarifaHora() == null ? BigDecimal.ZERO : entity.getTarifaHora();
        BigDecimal descuento = entity.getDescuento() == null ? BigDecimal.ZERO : entity.getDescuento();
        return horas.multiply(tarifa).subtract(descuento);
    }
}
