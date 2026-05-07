package com.padsa.recursos.controller;

import com.padsa.recursos.dto.HorasMesRecursoRequestDTO;
import com.padsa.recursos.dto.HorasMesRecursoResponseDTO;
import com.padsa.recursos.service.HorasMesRecursoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/horas-mes-recursos")
@RequiredArgsConstructor
public class HorasMesRecursoController {

    private final HorasMesRecursoService service;

    @PostMapping
    public ResponseEntity<HorasMesRecursoResponseDTO> create(@Valid @RequestBody HorasMesRecursoRequestDTO request) {
        HorasMesRecursoResponseDTO response = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HorasMesRecursoResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody HorasMesRecursoRequestDTO request) {
        HorasMesRecursoResponseDTO response = service.update(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HorasMesRecursoResponseDTO> findById(@PathVariable Long id) {
        HorasMesRecursoResponseDTO response = service.findById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<HorasMesRecursoResponseDTO>> findAll() {
        List<HorasMesRecursoResponseDTO> response = service.findAll();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filtrar")
    public ResponseEntity<List<HorasMesRecursoResponseDTO>> findWithFilters(
            @RequestParam(required = false) Long empleadoId,
            @RequestParam(required = false) Long proyectoId,
            @RequestParam(required = false) LocalDate fechaInicio,
            @RequestParam(required = false) LocalDate fechaFin) {
        List<HorasMesRecursoResponseDTO> response = service.findWithFilters(empleadoId, proyectoId, fechaInicio, fechaFin);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) {
        String response = service.uploadFile(file);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/upload-multiple")
    public ResponseEntity<String> uploadMultiple(@RequestParam("files") List<MultipartFile> files) {
        String response = service.uploadMultiple(files);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
