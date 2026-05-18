package com.padsa.recursos.controller;

import com.padsa.recursos.dto.ValesRequestDTO;
import com.padsa.recursos.dto.ValesResponseDTO;
import com.padsa.recursos.service.ValesService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vales")
@RequiredArgsConstructor
public class ValesController {

    private final ValesService service;

    @PostMapping
    public ResponseEntity<ValesResponseDTO> create(@Valid @RequestBody ValesRequestDTO request) {
        ValesResponseDTO response = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ValesResponseDTO> update(@PathVariable Long id, 
                                                     @Valid @RequestBody ValesRequestDTO request) {
        ValesResponseDTO response = service.update(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ValesResponseDTO> findById(@PathVariable Long id) {
        ValesResponseDTO response = service.findById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<ValesResponseDTO>> findAll() {
        List<ValesResponseDTO> response = service.findAll();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/empleado/{empleadoId}")
    public ResponseEntity<List<ValesResponseDTO>> findByEmpleadoId(@PathVariable Long empleadoId) {
        List<ValesResponseDTO> response = service.findByEmpleadoId(empleadoId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
