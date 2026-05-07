package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.ProveedorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProveedorRepository extends JpaRepository<ProveedorEntity, Long> {

    Optional<ProveedorEntity> findByClave(String clave);

    boolean existsByClave(String clave);
}
