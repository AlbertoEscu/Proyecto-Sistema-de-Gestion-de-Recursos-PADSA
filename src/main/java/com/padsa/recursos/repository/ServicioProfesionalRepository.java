package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.ServicioProfesionalEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ServicioProfesionalRepository extends JpaRepository<ServicioProfesionalEntity, Long> {

    Optional<ServicioProfesionalEntity> findByClave(String clave);

    boolean existsByClave(String clave);

    long countByEstatus(String estatus);

    List<ServicioProfesionalEntity> findAllByEstatus(String estatus);

    @Query("""
            SELECT s FROM ServicioProfesionalEntity s
            JOIN FETCH s.empleado
            JOIN FETCH s.regimenFiscal
            WHERE s.estatus = 'A'
            """)
    List<ServicioProfesionalEntity> findAllActiveWithRelations();

    @Query("""
            SELECT s FROM ServicioProfesionalEntity s
            JOIN FETCH s.empleado
            JOIN FETCH s.regimenFiscal
            WHERE s.id = :id
            """)
    Optional<ServicioProfesionalEntity> findByIdWithRelations(Long id);
}
