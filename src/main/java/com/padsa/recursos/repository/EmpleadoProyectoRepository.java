package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.EmpleadoProyectoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmpleadoProyectoRepository extends JpaRepository<EmpleadoProyectoEntity, Long> {

    Optional<EmpleadoProyectoEntity> findByClave(String clave);

    boolean existsByClave(String clave);

    @Query("""
                SELECT ep
                FROM EmpleadoProyectoEntity ep
                JOIN FETCH ep.empleado e
                JOIN FETCH ep.proyecto p
                WHERE ep.estatus = 'A'
            """)
    List<EmpleadoProyectoEntity> findAllActivosWithRelations();

    @Query("""
                SELECT ep
                FROM EmpleadoProyectoEntity ep
                JOIN FETCH ep.empleado e
                JOIN FETCH ep.proyecto p
                WHERE ep.id = :id
            """)
    Optional<EmpleadoProyectoEntity> findByIdWithRelations(@Param("id") Long id);
    boolean existsByEmpleadoIdAndProyectoId(Long empleadoId, Long proyectoId);
}
