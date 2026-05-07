package com.padsa.recursos.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Details of a single row error during Excel processing.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExcelRowErrorDTO {

    private int rowNumber;
    private String empClave;
    private String reason;
    private LocalDateTime timestamp;

    @Override
    public String toString() {
        return String.format("Row %d [empClave=%s]: %s", rowNumber, empClave, reason);
    }
}
