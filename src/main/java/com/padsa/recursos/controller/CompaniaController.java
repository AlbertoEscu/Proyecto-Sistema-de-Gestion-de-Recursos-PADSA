package com.padsa.recursos.controller;

import com.padsa.recursos.dto.CompaniaCatalogoDTO;
import com.padsa.recursos.dto.CompaniaRequestDTO;
import com.padsa.recursos.dto.CompaniaResponseDTO;
import com.padsa.recursos.repository.CompaniaRepository;
import com.padsa.recursos.service.CompaniaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/companias")
@RequiredArgsConstructor
public class CompaniaController {

    private final CompaniaService service;
    private final CompaniaRepository repository;

    @PostMapping
    public ResponseEntity<CompaniaResponseDTO> create(@Valid @RequestBody CompaniaRequestDTO request) {

        CompaniaResponseDTO response = service.create(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @PutMapping("/{id}")
    public ResponseEntity<CompaniaResponseDTO> update(@PathVariable Long id,
            @Valid @RequestBody CompaniaRequestDTO request) {

        CompaniaResponseDTO response = service.update(id, request);

        return ResponseEntity.ok(response);

    }

    @GetMapping("/{id}")
    public ResponseEntity<CompaniaResponseDTO> findById(@PathVariable Long id) {

        CompaniaResponseDTO response = service.findById(id);

        return ResponseEntity.ok(response);

    }

    @GetMapping
    public ResponseEntity<List<CompaniaResponseDTO>> findAll() {

        List<CompaniaResponseDTO> response = service.findAll();

        return ResponseEntity.ok(response);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.noContent().build();

    }

    @GetMapping("/catalogo")
    public List<CompaniaCatalogoDTO> catalogo() {
        return repository.findCatalogo();
    }

}
