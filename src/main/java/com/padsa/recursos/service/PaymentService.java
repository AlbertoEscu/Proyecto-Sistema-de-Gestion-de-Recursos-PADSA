package com.padsa.recursos.service;

import com.padsa.recursos.dto.PaymentRequestDTO;
import com.padsa.recursos.dto.PaymentResponseDTO;
import com.padsa.recursos.model.enums.PaymentStatus;

import java.util.List;

public interface PaymentService {

    PaymentResponseDTO create(PaymentRequestDTO request);

    PaymentResponseDTO update(Long id, PaymentRequestDTO request);

    PaymentResponseDTO findById(Long id);

    List<PaymentResponseDTO> findAll();

    List<PaymentResponseDTO> findWithFilters(Long empleadoId, Short mes, Short anio, PaymentStatus status);

    void delete(Long id);

    List<PaymentResponseDTO> calculateCurrentMonth();
}
