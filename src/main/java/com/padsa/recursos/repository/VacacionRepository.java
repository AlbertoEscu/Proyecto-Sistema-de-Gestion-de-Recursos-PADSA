package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.VacacionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VacacionRepository extends JpaRepository<VacacionEntity, Long> {

    Optional<VacacionEntity> findByClave(String clave);

    boolean existsByClave(String clave);
}
