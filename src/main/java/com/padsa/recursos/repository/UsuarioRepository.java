package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {

    Optional<UsuarioEntity> findByUsername(String username);

    boolean existsByUsername(String username);

    Optional<UsuarioEntity> findByClave(String clave);

    boolean existsByClave(String clave);
}
