package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<PaymentEntity, Long>, JpaSpecificationExecutor<PaymentEntity> {

    Optional<PaymentEntity> findByEmpleado_IdAndProyecto_IdAndMesAndAnio(Long empleadoId, Long proyectoId, Short mes, Short anio);

    boolean existsByClave(String clave);

    @org.springframework.data.jpa.repository.Query("""
            SELECT p FROM PaymentEntity p
            JOIN FETCH p.empleado
            JOIN FETCH p.proyecto
            WHERE p.estatus = 'A'
            """)
    java.util.List<PaymentEntity> findAllActiveWithRelations();

    @org.springframework.data.jpa.repository.Query("""
            SELECT p FROM PaymentEntity p
            JOIN FETCH p.empleado
            JOIN FETCH p.proyecto
            WHERE p.id = :id
            """)
    Optional<PaymentEntity> findByIdWithRelations(@org.springframework.data.repository.query.Param("id") Long id);
}
