package com.padsa.recursos.controller;

import com.padsa.recursos.dto.EmpleadoProyectoRequestDTO;
import com.padsa.recursos.dto.EmpleadoProyectoResponseDTO;
import com.padsa.recursos.service.EmpleadoProyectoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/empleado-proyectos")
@RequiredArgsConstructor
public class EmpleadoProyectoController {

    private final EmpleadoProyectoService service;

    @PostMapping
    public ResponseEntity<EmpleadoProyectoResponseDTO> create(@Valid @RequestBody EmpleadoProyectoRequestDTO request) {

        EmpleadoProyectoResponseDTO response = service.create(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @PutMapping("/{id}")
    public ResponseEntity<EmpleadoProyectoResponseDTO> update(@PathVariable Long id, @Valid @RequestBody EmpleadoProyectoRequestDTO request) {

        EmpleadoProyectoResponseDTO response = service.update(id, request);

        return ResponseEntity.ok(response);

    }

    @GetMapping("/{id}")
    public ResponseEntity<EmpleadoProyectoResponseDTO> findById(@PathVariable Long id) {

        EmpleadoProyectoResponseDTO response = service.findById(id);

        return ResponseEntity.ok(response);

    }

    @GetMapping
    public ResponseEntity<List<EmpleadoProyectoResponseDTO>> findAll() {

        List<EmpleadoProyectoResponseDTO> response = service.findAll();

        return ResponseEntity.ok(response);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.noContent().build();

    }

}
