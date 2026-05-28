package com.padsa.recursos.controller;

import com.padsa.recursos.dto.EmpleadoCatalogoDTO;
import com.padsa.recursos.dto.EmpleadoRequestDTO;
import com.padsa.recursos.dto.EmpleadoResponseDTO;
import com.padsa.recursos.service.EmpleadoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/empleados")
@RequiredArgsConstructor
public class EmpleadoController {

    private final EmpleadoService service;

    @PostMapping
    public ResponseEntity<EmpleadoResponseDTO> create(@Valid @RequestBody EmpleadoRequestDTO request) {

        EmpleadoResponseDTO response = service.create(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @PutMapping("/{id}")
    public ResponseEntity<EmpleadoResponseDTO> update(@PathVariable Long id, @Valid @RequestBody EmpleadoRequestDTO request) {

        EmpleadoResponseDTO response = service.update(id, request);

        return ResponseEntity.ok(response);

    }

    @GetMapping("/{id}")
    public ResponseEntity<EmpleadoResponseDTO> findById(@PathVariable Long id) {

        EmpleadoResponseDTO response = service.findById(id);

        return ResponseEntity.ok(response);

    }

    @GetMapping
    public ResponseEntity<List<EmpleadoResponseDTO>> findAll() {

        List<EmpleadoResponseDTO> response = service.findAll();

        return ResponseEntity.ok(response);

    }

    @GetMapping("/catalogo")
    public ResponseEntity<List<EmpleadoCatalogoDTO>> catalogo() {
        List<EmpleadoCatalogoDTO> response = service.findCatalogo();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.noContent().build();

    }

}
