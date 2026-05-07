package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.HorasMesRecursoEntity;
import com.padsa.recursos.model.projection.HorasAgregadasProjection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface HorasMesRecursoRepository extends JpaRepository<HorasMesRecursoEntity, Long>,
                JpaSpecificationExecutor<HorasMesRecursoEntity> {
        Optional<HorasMesRecursoEntity> findByClave(String clave);

        boolean existsByClave(String clave);

        @Modifying
        @Transactional
        @Query("DELETE FROM HorasMesRecursoEntity h WHERE h.empleado.id = :empleadoId AND h.fecha BETWEEN :fechaInicio AND :fechaFin")
        void deleteByEmpleadoAndFechaRange(@Param("empleadoId") Long empleadoId,
                        @Param("fechaInicio") LocalDate fechaInicio, @Param("fechaFin") LocalDate fechaFin);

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

        @Query(value = """
                            SELECT
                                hmr.empleado_id AS empleadoId,
                                hmr.proyecto_id AS proyectoId,
                                EXTRACT(MONTH FROM hmr.fecha) AS mes,
                                EXTRACT(YEAR FROM hmr.fecha) AS anio,
                                SUM(hmr.horas) AS horas
                            FROM horas_mes_recurso hmr
                            WHERE EXTRACT(MONTH FROM hmr.fecha) = :mes
                              AND EXTRACT(YEAR FROM hmr.fecha) = :anio
                            GROUP BY
                                hmr.empleado_id,
                                hmr.proyecto_id,
                                EXTRACT(MONTH FROM hmr.fecha),
                                EXTRACT(YEAR FROM hmr.fecha)
                        """, nativeQuery = true)
        List<HorasAgregadasProjection> obtenerHorasAgrupadasPorMes(
                        @Param("mes") short mes,
                        @Param("anio") short anio);

        @Query(value = """
                            SELECT
                                hmr.empleado_id AS empleadoId,
                                hmr.proyecto_id AS proyectoId,
                                EXTRACT(MONTH FROM hmr.fecha) AS mes,
                                EXTRACT(YEAR FROM hmr.fecha) AS anio,
                                SUM(hmr.horas) AS horas
                            FROM horas_mes_recurso hmr
                            WHERE hmr.empleado_id = :empleadoId
                              AND EXTRACT(MONTH FROM hmr.fecha) = :mes
                              AND EXTRACT(YEAR FROM hmr.fecha) = :anio
                            GROUP BY
                                hmr.empleado_id,
                                hmr.proyecto_id,
                                EXTRACT(MONTH FROM hmr.fecha),
                                EXTRACT(YEAR FROM hmr.fecha)
                        """, nativeQuery = true)
        List<HorasAgregadasProjection> obtenerHorasAgrupadasPorEmpleadoMes(
                        @Param("empleadoId") Long empleadoId,
                        @Param("mes") short mes,
                        @Param("anio") short anio);
}

