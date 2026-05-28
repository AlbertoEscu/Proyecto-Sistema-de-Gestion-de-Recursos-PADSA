package com.padsa.recursos.controller;

import com.padsa.recursos.dto.PaymentRequestDTO;
import com.padsa.recursos.dto.PaymentResponseDTO;
import com.padsa.recursos.model.enums.PaymentStatus;
import com.padsa.recursos.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService service;

    @PostMapping
    public ResponseEntity<PaymentResponseDTO> create(@Valid @RequestBody PaymentRequestDTO request) {
        PaymentResponseDTO response = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PaymentResponseDTO> update(@PathVariable Long id,
            @Valid @RequestBody PaymentRequestDTO request) {
        PaymentResponseDTO response = service.update(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponseDTO> findById(@PathVariable Long id) {
        PaymentResponseDTO response = service.findById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<PaymentResponseDTO>> findAll() {
        List<PaymentResponseDTO> response = service.findAll();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/filtrar")
    public ResponseEntity<List<PaymentResponseDTO>> findWithFilters(
            @RequestParam(required = false) Long empleadoId,
            @RequestParam(required = false) Short mes,
            @RequestParam(required = false) Short anio,
            @RequestParam(required = false) PaymentStatus status) {
        List<PaymentResponseDTO> response = service.findWithFilters(empleadoId, mes, anio, status);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/calculate")
    public ResponseEntity<List<PaymentResponseDTO>> calculateCurrentMonth() {
        List<PaymentResponseDTO> response = service.calculateCurrentMonth();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
