package com.padsa.recursos.controller;

import com.padsa.recursos.dto.EquiposRequestDTO;
import com.padsa.recursos.dto.EquiposResponseDTO;
import com.padsa.recursos.service.EquiposService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipos")
@RequiredArgsConstructor
public class EquiposController {

    private final EquiposService service;

    @PostMapping
    public ResponseEntity<EquiposResponseDTO> create(@Valid @RequestBody EquiposRequestDTO request) {
        EquiposResponseDTO response = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquiposResponseDTO> update(@PathVariable Long id, 
                                                     @Valid @RequestBody EquiposRequestDTO request) {
        EquiposResponseDTO response = service.update(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquiposResponseDTO> findById(@PathVariable Long id) {
        EquiposResponseDTO response = service.findById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<EquiposResponseDTO>> findAll() {
        List<EquiposResponseDTO> response = service.findAll();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/empleado/{empleadoId}")
    public ResponseEntity<List<EquiposResponseDTO>> findByEmpleadoId(@PathVariable Long empleadoId) {
        List<EquiposResponseDTO> response = service.findByEmpleadoId(empleadoId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
