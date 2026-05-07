package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.LiderPorCompaniaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LiderPorCompaniaRepository extends JpaRepository<LiderPorCompaniaEntity, Long> {

    Optional<LiderPorCompaniaEntity> findByClave(String clave);

    boolean existsByClave(String clave);
}
