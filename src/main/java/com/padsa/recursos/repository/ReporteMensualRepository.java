package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.ReporteMensualEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ReporteMensualRepository extends JpaRepository<ReporteMensualEntity, Long> {

    Optional<ReporteMensualEntity> findByClave(String clave);

    boolean existsByClave(String clave);
}