package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.EmpleadoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmpleadoRepository extends JpaRepository<EmpleadoEntity, Long> {

    Optional<EmpleadoEntity> findByClave(String clave);

    boolean existsByClave(String clave);

    @Query("""
                SELECT e FROM EmpleadoEntity e
                LEFT JOIN FETCH e.compania
                LEFT JOIN FETCH e.perfil
            """)
    List<EmpleadoEntity> findAllWithRelations();

    @Query("""
                SELECT e
                FROM EmpleadoEntity e
                LEFT JOIN FETCH e.compania
                LEFT JOIN FETCH e.perfil
                WHERE e.id = :id
            """)
    Optional<EmpleadoEntity> findByIdWithRelations(Long id);

}