package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.PerfilEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PerfilRepository extends JpaRepository<PerfilEntity, Long> {

    Optional<PerfilEntity> findByClave(String clave);

    boolean existsByClave(String clave);

    long countByEstatus(String estatus);
}
