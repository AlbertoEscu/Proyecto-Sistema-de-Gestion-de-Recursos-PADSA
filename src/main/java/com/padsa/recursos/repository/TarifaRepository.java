package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.TarifaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TarifaRepository extends JpaRepository<TarifaEntity, Long> {

        Optional<TarifaEntity> findByClave(String clave);

        boolean existsByClave(String clave);

        long countByEstatus(String estatus);

        @Query("""
                        SELECT t FROM TarifaEntity t
                        JOIN FETCH t.proyecto
                        JOIN FETCH t.empleado
                        WHERE t.estatus = 'A'
                        """)
        List<TarifaEntity> findAllActiveWithRelations();

        @Query("""
                        SELECT t FROM TarifaEntity t
                        JOIN FETCH t.proyecto
                        JOIN FETCH t.empleado
                        WHERE t.id = :id
                        """)
        Optional<TarifaEntity> findByIdWithRelations(Long id);

        Optional<TarifaEntity> findByEmpleado_IdAndProyecto_Id(Long empleadoId, Long proyectoId);
}

