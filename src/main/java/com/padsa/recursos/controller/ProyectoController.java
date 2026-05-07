package com.padsa.recursos.controller;

import com.padsa.recursos.dto.ProyectoRequestDTO;
import com.padsa.recursos.dto.ProyectoResponseDTO;
import com.padsa.recursos.service.ProyectoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
@RequiredArgsConstructor
public class ProyectoController {

    private final ProyectoService service;

    @PostMapping
    public ResponseEntity<ProyectoResponseDTO> create(@Valid @RequestBody ProyectoRequestDTO request) {

        ProyectoResponseDTO response = service.create(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @PutMapping("/{id}")
    public ResponseEntity<ProyectoResponseDTO> update(@PathVariable Long id, @Valid @RequestBody ProyectoRequestDTO request) {

        ProyectoResponseDTO response = service.update(id, request);

        return ResponseEntity.ok(response);

    }

    @GetMapping("/{id}")
    public ResponseEntity<ProyectoResponseDTO> findById(@PathVariable Long id) {

        ProyectoResponseDTO response = service.findById(id);

        return ResponseEntity.ok(response);

    }

    @GetMapping
    public ResponseEntity<List<ProyectoResponseDTO>> findAll() {

        List<ProyectoResponseDTO> response = service.findAll();

        return ResponseEntity.ok(response);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.noContent().build();

    }

}
