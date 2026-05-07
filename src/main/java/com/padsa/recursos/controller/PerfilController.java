package com.padsa.recursos.controller;

import com.padsa.recursos.dto.PerfilCatalogoDTO;
import com.padsa.recursos.dto.PerfilRequestDTO;
import com.padsa.recursos.dto.PerfilResponseDTO;
import com.padsa.recursos.repository.PerfilRepository;
import com.padsa.recursos.service.PerfilService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/perfiles")
@RequiredArgsConstructor
public class PerfilController {

    private final PerfilService service;
    private final PerfilRepository repository;

    /**
     * ==========================================
     * CREATE
     * ==========================================
     */
    @PostMapping
    public ResponseEntity<PerfilResponseDTO> create(
            @Valid @RequestBody PerfilRequestDTO request) {

        PerfilResponseDTO response = service.create(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * ==========================================
     * UPDATE
     * ==========================================
     */
    @PutMapping("/{id}")
    public ResponseEntity<PerfilResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody PerfilRequestDTO request) {

        PerfilResponseDTO response = service.update(id, request);

        return ResponseEntity.ok(response);
    }

    /**
     * ==========================================
     * GET BY ID
     * ==========================================
     */
    @GetMapping("/{id}")
    public ResponseEntity<PerfilResponseDTO> findById(
            @PathVariable Long id) {

        PerfilResponseDTO response = service.findById(id);

        return ResponseEntity.ok(response);
    }

    /**
     * ==========================================
     * GET ALL
     * ==========================================
     */
    @GetMapping
    public ResponseEntity<List<PerfilResponseDTO>> findAll() {

        List<PerfilResponseDTO> response = service.findAll();

        return ResponseEntity.ok(response);
    }

    /**
     * ==========================================
     * DELETE (SOFT DELETE)
     * ==========================================
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/catalogo")
    public List<PerfilCatalogoDTO> catalogo() {
        return repository.findAll().stream()
                .filter(e -> "A".equals(e.getEstatus()))
                .map(e -> new PerfilCatalogoDTO(e.getId(), e.getClave()))
                .toList();
    }

}
