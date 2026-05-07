package com.padsa.recursos.controller;

import com.padsa.recursos.dto.TarifaRequestDTO;
import com.padsa.recursos.dto.TarifaResponseDTO;
import com.padsa.recursos.service.TarifaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * Controlador REST para gestión de Tarifas
 * Proporciona endpoints CRUD para operaciones con tarifas
 */
@RestController
@RequestMapping("/api/tarifas")
@RequiredArgsConstructor
public class TarifaController {

    private final TarifaService tarifaService;

    /**
     * Crear una nueva tarifa
     */
    @PostMapping
    public ResponseEntity<TarifaResponseDTO> create(@Valid @RequestBody TarifaRequestDTO request) {
        TarifaResponseDTO response = tarifaService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Actualizar una tarifa existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<TarifaResponseDTO> update(
        @PathVariable Long id,
        @Valid @RequestBody TarifaRequestDTO request) {

        TarifaResponseDTO response = tarifaService.update(id, request);
        return ResponseEntity.ok(response);
    }

    /**
     * Obtener una tarifa por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<TarifaResponseDTO> findById(@PathVariable Long id) {
        TarifaResponseDTO response = tarifaService.findById(id);
        return ResponseEntity.ok(response);
    }

    /**
     * Obtener todas las tarifas activas
     */
    @GetMapping
    public ResponseEntity<List<TarifaResponseDTO>> findAll() {
        List<TarifaResponseDTO> response = tarifaService.findAll();
        return ResponseEntity.ok(response);
    }

    /**
     * Eliminar lógicamente una tarifa (soft delete)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        tarifaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
