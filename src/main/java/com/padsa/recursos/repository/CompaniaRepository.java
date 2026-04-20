package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.CompaniaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CompaniaRepository extends JpaRepository<CompaniaEntity, Long> {

    Optional<CompaniaEntity> findByClave(String clave);

    boolean existsByClave(String clave);
}