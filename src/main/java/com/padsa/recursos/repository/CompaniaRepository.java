package com.padsa.recursos.repository;

import com.padsa.recursos.dto.CompaniaCatalogoDTO;
import com.padsa.recursos.model.entity.CompaniaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompaniaRepository extends JpaRepository<CompaniaEntity, Long> {

    Optional<CompaniaEntity> findByClave(String clave);

    boolean existsByClave(String clave);

    long countByEstatus(String estatus);

    @Query("""
                SELECT new com.padsa.recursos.dto.CompaniaCatalogoDTO(c.id, c.clave)
                FROM CompaniaEntity c
                WHERE c.estatus = 'A'
            """)
    List<CompaniaCatalogoDTO> findCatalogo();
}
