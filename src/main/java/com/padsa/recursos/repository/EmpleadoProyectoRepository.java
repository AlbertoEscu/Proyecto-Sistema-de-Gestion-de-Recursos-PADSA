package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.EmpleadoProyectoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmpleadoProyectoRepository extends JpaRepository<EmpleadoProyectoEntity, Long> {

    Optional<EmpleadoProyectoEntity> findByClave(String clave);

    boolean existsByClave(String clave);
}