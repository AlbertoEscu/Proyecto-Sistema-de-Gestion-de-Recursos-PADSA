package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<ClienteEntity, Long> {

    Optional<ClienteEntity> findByClave(String clave);

    boolean existsByClave(String clave);

    long countByEstatus(String estatus);
}
