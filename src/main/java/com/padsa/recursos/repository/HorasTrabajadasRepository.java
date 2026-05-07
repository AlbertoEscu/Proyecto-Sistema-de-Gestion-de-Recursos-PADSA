package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.HorasTrabajadasEntity;
import com.padsa.recursos.model.projection.HorasAgregadasProjection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HorasTrabajadasRepository extends JpaRepository<HorasTrabajadasEntity, Long> {

    Optional<HorasTrabajadasEntity> findByClave(String clave);

    boolean existsByClave(String clave);

    Optional<HorasTrabajadasEntity> findByEmpleadoIdAndProyectoIdAndMesAndAnio(
            Long empleadoId,
            Long proyectoId,
            Short mes,
            Short anio
    );

    // =========================
    // 🔥 NUEVO MÉTODO NECESARIO
    // =========================
    List<HorasTrabajadasEntity> findByMesAndAnio(Short mes, Short anio);

    @Query(value = """
        SELECT 
            hmr.empleado_id AS empleadoId,
            hmr.proyecto_id AS proyectoId,
            EXTRACT(MONTH FROM hmr.fecha) AS mes,
            EXTRACT(YEAR FROM hmr.fecha) AS anio,
            SUM(hmr.horas) AS horas
        FROM horas_mes_recurso hmr
        GROUP BY 
            hmr.empleado_id,
            hmr.proyecto_id,
            EXTRACT(MONTH FROM hmr.fecha),
            EXTRACT(YEAR FROM hmr.fecha)
    """, nativeQuery = true)
    List<HorasAgregadasProjection> obtenerHorasAgrupadas();
}
