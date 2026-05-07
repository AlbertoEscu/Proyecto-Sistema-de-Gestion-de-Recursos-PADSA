package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.PagoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PagoRepository extends JpaRepository<PagoEntity, Long> {

    Optional<PagoEntity> findByClave(String clave);

    boolean existsByClave(String clave);
}
