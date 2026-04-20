package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.ProyectoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProyectoRepository extends JpaRepository<ProyectoEntity, Long> {

    Optional<ProyectoEntity> findByClave(String clave);

    boolean existsByClave(String clave);
}