package com.DentalFine.Dental_Fine_BackEnd.dto.requests;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * Cuerpo POST /citas/agendar (ContratoApi). Incluye campos opcionales de pre-triaje clínico.
 */
public record AgendarCitaRequest(
        @NotNull(message = "El pacienteId es obligatorio")
        @JsonProperty("pacienteId") Long pacienteId,

        @NotNull(message = "El dentistaId es obligatorio")
        @JsonProperty("dentistaId") Long dentistaId,

        @NotNull(message = "La fechaHoraInicio es obligatoria")
        @JsonProperty("fechaHoraInicio") LocalDateTime fechaHoraInicio,

        @NotNull(message = "La fechaHoraFin es obligatoria")
        @JsonProperty("fechaHoraFin") LocalDateTime fechaHoraFin,

        // Pre-triaje opcional (motivo, síntomas, evolución y medicación previa)
        @JsonProperty("motivoConsulta") String motivoConsulta,
        @JsonProperty("signosSintomas") String signosSintomas,
        @JsonProperty("tiempoEvolucion") String tiempoEvolucion,
        @JsonProperty("medicamentosTomados") String medicamentosTomados,
        @JsonProperty("ayudoMedicamento") Boolean ayudoMedicamento
) {
    public AgendarCitaRequest(Long pacienteId, Long dentistaId, LocalDateTime fechaHoraInicio, LocalDateTime fechaHoraFin) {
        this(pacienteId, dentistaId, fechaHoraInicio, fechaHoraFin, null, null, null, null, null);
    }
}
