package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.RegimenFiscalEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RegimenFiscalRepository extends JpaRepository<RegimenFiscalEntity, Long> {

    Optional<RegimenFiscalEntity> findByClave(String clave);

    boolean existsByClave(String clave);

    long countByEstatus(String estatus);

    List<RegimenFiscalEntity> findAllByEstatus(String estatus);
}
