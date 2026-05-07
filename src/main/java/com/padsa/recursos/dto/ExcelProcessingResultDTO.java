package com.padsa.recursos.dto;

import com.padsa.recursos.model.entity.HorasMesRecursoEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Result of Excel processing operation with statistics and error tracking.
 * Provides detailed information about which records were processed, skipped, and why.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExcelProcessingResultDTO {

    private LocalDateTime processedAt;
    private int totalRows;
    private int successfulRows;
    private int skippedRows;
    private List<ExcelRowErrorDTO> errors;

    @Builder.Default
    private List<String> warnings = new ArrayList<>();

    @Builder.Default
    private List<HorasMesRecursoEntity> entities = new ArrayList<>();

    /**
     * Get the success percentage.
     */
    public double getSuccessPercentage() {
        if (totalRows == 0) return 0.0;
        return (double) successfulRows / totalRows * 100;
    }

    public void addError(int rowNumber, String empClave, String reason) {
        if (errors == null) {
            errors = new ArrayList<>();
        }
        errors.add(ExcelRowErrorDTO.builder()
                .rowNumber(rowNumber)
                .empClave(empClave)
                .reason(reason)
                .timestamp(LocalDateTime.now())
                .build());
    }

    public void addWarning(String warning) {
        if (warnings == null) {
            warnings = new ArrayList<>();
        }
        warnings.add(warning);
    }

    public String getSummary() {
        return String.format(
                "Procesamiento completado: %d total | %d exitosos (%.1f%%) | %d ignorados",
                totalRows, successfulRows, getSuccessPercentage(), skippedRows
        );
    }
}
