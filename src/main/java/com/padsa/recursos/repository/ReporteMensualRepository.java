package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.ReporteMensualEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ReporteMensualRepository extends JpaRepository<ReporteMensualEntity, Long> {

        Optional<ReporteMensualEntity> findByClave(String clave);

        boolean existsByClave(String clave);

        Optional<ReporteMensualEntity> findByEmpleadoIdAndProyectoIdAndMesAndAnio(
                        Long empleadoId,
                        Long proyectoId,
                        Short mes,
                        Short anio);

        Optional<ReporteMensualEntity> findByEmpleado_IdAndProyecto_IdAndMesAndAnio(
                        Long empleadoId,
                        Long proyectoId,
                        Short mes,
                        Short anio);

        @Query("""
                            SELECT r FROM ReporteMensualEntity r
                            WHERE (:proyectoId IS NULL OR r.proyecto.id = :proyectoId)
                            AND (:fechaInicio IS NULL OR r.fecha >= :fechaInicio)
                            AND (:fechaFin IS NULL OR r.fecha <= :fechaFin)
                        """)
        List<ReporteMensualEntity> findByFilters(
                        @Param("proyectoId") Long proyectoId,
                        @Param("fechaInicio") LocalDate fechaInicio,
                        @Param("fechaFin") LocalDate fechaFin);

}
