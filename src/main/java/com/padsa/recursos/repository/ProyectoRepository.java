package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.ProyectoEntity;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProyectoRepository extends JpaRepository<ProyectoEntity, Long> {

    Optional<ProyectoEntity> findByClave(String clave);

    boolean existsByClave(String clave);

    long countByEstatus(String estatus);

    Optional<ProyectoEntity> findByNombreIgnoreCase(String nombre);

    @Query("""
            SELECT p
            FROM ProyectoEntity p
            JOIN FETCH p.cliente
            WHERE p.estatus = 'A'
            """)
    List<ProyectoEntity> findAllActivosWithCliente();


    @EntityGraph(attributePaths = { "cliente" })
    Optional<ProyectoEntity> findById(Long id);
}
