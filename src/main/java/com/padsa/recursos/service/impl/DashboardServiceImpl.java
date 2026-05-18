package com.padsa.recursos.service.impl;

import com.padsa.recursos.dto.DashboardKpisResponseDTO;
import com.padsa.recursos.repository.ClienteRepository;
import com.padsa.recursos.repository.CompaniaRepository;
import com.padsa.recursos.repository.EmpleadoRepository;
import com.padsa.recursos.repository.EquiposRepository;
import com.padsa.recursos.repository.PerfilRepository;
import com.padsa.recursos.repository.ProyectoRepository;
import com.padsa.recursos.repository.TarifaRepository;
import com.padsa.recursos.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final EmpleadoRepository empleadoRepository;
    private final PerfilRepository perfilRepository;
    private final ClienteRepository clienteRepository;
    private final ProyectoRepository proyectoRepository;
    private final CompaniaRepository companiaRepository;
    private final TarifaRepository tarifaRepository;
    private final EquiposRepository equiposRepository;

    @Override
    public DashboardKpisResponseDTO getKpis() {
        return DashboardKpisResponseDTO.builder()
                .personal(empleadoRepository.countByEstatus("A"))
                .perfiles(perfilRepository.countByEstatus("A"))
                .clientes(clienteRepository.countByEstatus("A"))
                .proyectos(proyectoRepository.countByEstatus("A"))
                .companias(companiaRepository.countByEstatus("A"))
                .tarifas(tarifaRepository.countByEstatus("A"))
                .equipos(equiposRepository.countByEstatus("A"))
                .build();
    }
}


