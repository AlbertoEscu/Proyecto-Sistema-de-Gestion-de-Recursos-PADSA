package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.EquiposEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EquiposRepository extends JpaRepository<EquiposEntity, Long> {

    @Query("""
        SELECT e FROM EquiposEntity e
        LEFT JOIN FETCH e.empleado
        """)
    List<EquiposEntity> findAllWithRelations();

    @Query("""
        SELECT e FROM EquiposEntity e
        LEFT JOIN FETCH e.empleado
        WHERE e.id = :id
        """)
    Optional<EquiposEntity> findByIdWithRelations(@Param("id") Long id);

    boolean existsByClave(String clave);

    @Query("""
        SELECT e FROM EquiposEntity e
        LEFT JOIN FETCH e.empleado
        WHERE e.empleado.id = :empleadoId
        """)
    List<EquiposEntity> findByEmpleadoId(@Param("empleadoId") Long empleadoId);

    long countByEstatus(String estatus);
}
