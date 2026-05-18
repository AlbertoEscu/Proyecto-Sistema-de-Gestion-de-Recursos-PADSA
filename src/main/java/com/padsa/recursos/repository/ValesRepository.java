package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.ValesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ValesRepository extends JpaRepository<ValesEntity, Long> {

    @Query("""
        SELECT v FROM ValesEntity v
        LEFT JOIN FETCH v.empleado
        """)
    List<ValesEntity> findAllWithRelations();

    @Query("""
        SELECT v FROM ValesEntity v
        LEFT JOIN FETCH v.empleado
        WHERE v.id = :id
        """)
    Optional<ValesEntity> findByIdWithRelations(@Param("id") Long id);

    boolean existsByClave(String clave);

    @Query("""
        SELECT v FROM ValesEntity v
        LEFT JOIN FETCH v.empleado
        WHERE v.empleado.id = :empleadoId
        """)
    List<ValesEntity> findByEmpleadoId(@Param("empleadoId") Long empleadoId);

    long countByEstatus(String estatus);
}
