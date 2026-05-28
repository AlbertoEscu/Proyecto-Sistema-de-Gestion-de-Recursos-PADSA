package com.padsa.recursos.repository;

import com.padsa.recursos.model.entity.PaymentEntity;
import com.padsa.recursos.model.enums.PaymentStatus;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

public class PaymentSpecification {

    public static Specification<PaymentEntity> byEmpleadoId(Long empleadoId) {
        return (root, query, cb) -> {
            if (empleadoId == null) {
                return null;
            }
            return cb.equal(root.get("empleado").get("id"), empleadoId);
        };
    }

    public static Specification<PaymentEntity> byMes(Short mes) {
        return (root, query, cb) -> {
            if (mes == null) {
                return null;
            }
            return cb.equal(root.get("mes"), mes);
        };
    }

    public static Specification<PaymentEntity> byAnio(Short anio) {
        return (root, query, cb) -> {
            if (anio == null) {
                return null;
            }
            return cb.equal(root.get("anio"), anio);
        };
    }

    public static Specification<PaymentEntity> byStatus(PaymentStatus status) {
        return (root, query, cb) -> {
            if (status == null) {
                return null;
            }
            return cb.equal(root.get("status"), status);
        };
    }

    public static Specification<PaymentEntity> activo() {
        return (root, query, cb) -> cb.equal(root.get("estatus"), "A");
    }

    public static Specification<PaymentEntity> withFetch() {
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
