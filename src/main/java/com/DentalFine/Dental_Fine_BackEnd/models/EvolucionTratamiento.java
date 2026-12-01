package com.DentalFine.Dental_Fine_BackEnd.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EvolucionTratamiento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String notasClinicas;
    private LocalDate fechaRegistro;
    private String piezaDental;
    private String procedimiento;

    // Signos Vitales / Somatometría y Diagnóstico CIE-10 (Referencia IMSS ECE)
    private Integer taSistolica;
    private Integer taDiastolica;
    private Integer glucosa;
    private Integer frecuenciaCardiaca;
    private Double temperatura;
    private Double peso;
    private Double talla;
    private String diagnosticoCie10;
    private String ocasionServicio;

    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "usuario"})
    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @JoinColumn(name = "dentista_id")
    private Dentista dentista;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "expediente_clinico_id")
    private ExpedienteClinico expedienteClinico;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "cita_id")
    private Cita cita;
}
