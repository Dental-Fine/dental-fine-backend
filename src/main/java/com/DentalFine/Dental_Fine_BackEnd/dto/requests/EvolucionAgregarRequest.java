package com.DentalFine.Dental_Fine_BackEnd.dto.requests;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public record EvolucionAgregarRequest(
        Long citaId,
        Long dentistaId,
        @NotBlank(message = "Las notas clínicas no pueden estar vacías")
        String notasClinicas,
        String piezaDental,
        String procedimiento,
        LocalDate fechaRegistro,
        Integer taSistolica,
        Integer taDiastolica,
        Integer glucosa,
        Integer frecuenciaCardiaca,
        Double temperatura,
        Double peso,
        Double talla,
        String diagnosticoCie10,
        String ocasionServicio
) {
    public EvolucionAgregarRequest(
            Long citaId,
            Long dentistaId,
            String notasClinicas,
            String piezaDental,
            String procedimiento,
            LocalDate fechaRegistro
    ) {
        this(citaId, dentistaId, notasClinicas, piezaDental, procedimiento, fechaRegistro,
                null, null, null, null, null, null, null, null, null);
    }
}
