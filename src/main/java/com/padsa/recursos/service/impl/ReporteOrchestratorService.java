package com.padsa.recursos.service.impl;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
public class ReporteOrchestratorService {

    private final ReporteMensualServiceImpl reporteMensualServiceImpl;
    private final HorasTrabajadasServiceimpl horasTrabajadasServiceimpl;

    ReporteOrchestratorService(HorasTrabajadasServiceimpl horasTrabajadasServiceimpl, ReporteMensualServiceImpl reporteMensualServiceImpl) {
        this.horasTrabajadasServiceimpl = horasTrabajadasServiceimpl;
        this.reporteMensualServiceImpl = reporteMensualServiceImpl;
    }

    @Transactional
public void procesarPipeline(Long empleadoId, LocalDate minFecha, LocalDate maxFecha) {
    // 2. MES AFECTADO
    LocalDate mesRef = minFecha;
    short mes = (short) mesRef.getMonthValue();
    short anio = (short) mesRef.getYear();


    // 1. AGREGACIÓN
    horasTrabajadasServiceimpl.procesarAgregacionHoras(empleadoId, mes, anio);


    // 3. REPORTE
    reporteMensualServiceImpl.generarReporteMensualMesAnterior();
}

}

