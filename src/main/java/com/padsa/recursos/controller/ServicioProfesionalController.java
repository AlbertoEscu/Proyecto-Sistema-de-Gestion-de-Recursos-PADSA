package com.padsa.recursos.controller;

import com.padsa.recursos.dto.ServicioProfesionalRequestDTO;
import com.padsa.recursos.dto.ServicioProfesionalResponseDTO;
import com.padsa.recursos.service.ServicioProfesionalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/servicios-profesionales")
@RequiredArgsConstructor
public class ServicioProfesionalController {

    private final ServicioProfesionalService service;

    @PostMapping
    public ResponseEntity<ServicioProfesionalResponseDTO> create(
            @Valid @RequestBody ServicioProfesionalRequestDTO request) {
        ServicioProfesionalResponseDTO response = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServicioProfesionalResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody ServicioProfesionalRequestDTO request) {
        ServicioProfesionalResponseDTO response = service.update(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServicioProfesionalResponseDTO> findById(@PathVariable Long id) {
        ServicioProfesionalResponseDTO response = service.findById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<ServicioProfesionalResponseDTO>> findAll() {
        List<ServicioProfesionalResponseDTO> response = service.findAll();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
