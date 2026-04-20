package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.HorasTrabajadasEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface HorasTrabajadasRepository extends JpaRepository<HorasTrabajadasEntity, Long> {

    Optional<HorasTrabajadasEntity> findByClave(String clave);

    boolean existsByClave(String clave);
}