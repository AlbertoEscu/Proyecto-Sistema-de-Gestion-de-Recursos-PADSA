package com.padsa.recursos.model.projection;

import java.math.BigDecimal;

public interface HorasAgregadasProjection {

    Long getEmpleadoId();
    Long getProyectoId();
    Short getMes();
    Short getAnio();
    BigDecimal getHoras();
}
