package com.DentalFine.Dental_Fine_BackEnd.dto.requests;

import java.util.Map;

public record OdontogramaActualizarRequest(
        Map<String, Object> estadoDientes,
        Boolean bolsaPeriodontal,
        Boolean gingivitis,
        String observacionesPeriodontales
) {
    public OdontogramaActualizarRequest(Map<String, Object> estadoDientes) {
        this(estadoDientes, null, null, null);
    }
}
