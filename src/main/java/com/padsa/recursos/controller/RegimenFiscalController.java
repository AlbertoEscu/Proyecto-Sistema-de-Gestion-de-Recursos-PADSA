package com.padsa.recursos.controller;

import com.padsa.recursos.dto.RegimenFiscalRequestDTO;
import com.padsa.recursos.dto.RegimenFiscalResponseDTO;
import com.padsa.recursos.service.RegimenFiscalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/regimenes-fiscales")
@RequiredArgsConstructor
public class RegimenFiscalController {

    private final RegimenFiscalService service;

    @PostMapping
    public ResponseEntity<RegimenFiscalResponseDTO> create(@Valid @RequestBody RegimenFiscalRequestDTO request) {
        RegimenFiscalResponseDTO response = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RegimenFiscalResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody RegimenFiscalRequestDTO request) {
        RegimenFiscalResponseDTO response = service.update(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegimenFiscalResponseDTO> findById(@PathVariable Long id) {
        RegimenFiscalResponseDTO response = service.findById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<RegimenFiscalResponseDTO>> findAll() {
        List<RegimenFiscalResponseDTO> response = service.findAll();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
