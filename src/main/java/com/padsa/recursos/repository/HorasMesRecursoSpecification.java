package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.HorasMesRecursoEntity;

import jakarta.persistence.criteria.JoinType;

import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public class HorasMesRecursoSpecification {

    /**
     * Filter by empleado ID
     */
    public static Specification<HorasMesRecursoEntity> byEmpleadoId(Long empleadoId) {
        return (root, query, cb) -> {
            if (empleadoId == null) {
                return null;
            }
            return cb.equal(root.get("empleado").get("id"), empleadoId);
        };
    }

    /**
     * Filter by proyecto ID
     */
    public static Specification<HorasMesRecursoEntity> byProyectoId(Long proyectoId) {
        return (root, query, cb) -> {
            if (proyectoId == null) {
                return null;
            }
            return cb.equal(root.get("proyecto").get("id"), proyectoId);
        };
    }

    /**
     * Filter by fecha inicio (fecha >= fechaInicio)
     */
    public static Specification<HorasMesRecursoEntity> byFechaInicio(LocalDate fechaInicio) {
        return (root, query, cb) -> {
            if (fechaInicio == null) {
                return null;
            }
            return cb.greaterThanOrEqualTo(root.get("fecha"), fechaInicio);
        };
    }

    /**
     * Filter by fecha fin (fecha <= fechaFin)
     */
    public static Specification<HorasMesRecursoEntity> byFechaFin(LocalDate fechaFin) {
        return (root, query, cb) -> {
            if (fechaFin == null) {
                return null;
            }
            return cb.lessThanOrEqualTo(root.get("fecha"), fechaFin);
        };
    }

    /**
     * Filter by active status (estatus = 'A')
     */
    public static Specification<HorasMesRecursoEntity> activo() {
        return (root, query, cb) -> cb.equal(root.get("estatus"), "A");
    }

    public static Specification<HorasMesRecursoEntity> withFetch() {
        return (root, query, cb) -> {
            if (query.getResultType() != Long.class) {
                root.fetch("empleado", JoinType.LEFT);
                root.fetch("proyecto", JoinType.LEFT);
                query.distinct(true);
            }
            return cb.conjunction();
        };
    }
}

