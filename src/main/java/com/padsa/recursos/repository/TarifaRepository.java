package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.TarifaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TarifaRepository extends JpaRepository<TarifaEntity, Long> {

    Optional<TarifaEntity> findByClave(String clave);

    boolean existsByClave(String clave);
}