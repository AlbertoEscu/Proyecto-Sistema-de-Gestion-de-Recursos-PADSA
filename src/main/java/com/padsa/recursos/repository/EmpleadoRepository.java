package com.padsa.recursos.repository;

import com.padsa.recursos.dto.EmpleadoCatalogoDTO;
import com.padsa.recursos.model.entity.EmpleadoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmpleadoRepository extends JpaRepository<EmpleadoEntity, Long> {

    /**
     * Find an employee by its business key (emp_clave).
     * This method uses the clave field from BaseEntity which is mapped to emp_clave column.
     */
    Optional<EmpleadoEntity> findByClave(String clave);

    /**
     * Find an employee explicitly by emp_clave column.
     * More explicit than findByClave for clarity in business logic.
     * Maps to: SELECT e FROM EmpleadoEntity e WHERE e.clave = :empClave
     */
    @Query("SELECT e FROM EmpleadoEntity e WHERE e.clave = :empClave AND e.estatus = 'A'")
    Optional<EmpleadoEntity> findByEmpClaveActivo(String empClave);

    boolean existsByClave(String clave);

    long countByEstatus(String estatus);

    @Query("""
                SELECT new com.padsa.recursos.dto.EmpleadoCatalogoDTO(e.id, e.clave, e.nombreCompleto)
                FROM EmpleadoEntity e
                WHERE e.estatus = 'A'
            """)
    List<EmpleadoCatalogoDTO> findCatalogo();

    @Query("""
                SELECT e FROM EmpleadoEntity e
                LEFT JOIN FETCH e.compania
                LEFT JOIN FETCH e.perfil
            """)
    List<EmpleadoEntity> findAllWithRelations();

    @Query("""
                SELECT e
                FROM EmpleadoEntity e
                LEFT JOIN FETCH e.compania
                LEFT JOIN FETCH e.perfil
                WHERE e.id = :id
            """)
    Optional<EmpleadoEntity> findByIdWithRelations(Long id);

}
