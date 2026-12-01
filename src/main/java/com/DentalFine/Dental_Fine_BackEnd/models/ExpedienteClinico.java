package com.DentalFine.Dental_Fine_BackEnd.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExpedienteClinico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String alergias;
    private String enfermedadesCronicas;
    private String tipoSanguineo;
    private LocalDate fechaCreacion;

    // Antecedentes Personales Patológicos (APP)
    private Boolean alergiaAnestesia = false;
    private Boolean alergiaLatex = false;
    private Boolean hipertension = false;
    private Boolean diabetes = false;
    private Boolean cardiopatias = false;
    private Boolean problemasCoagulacion = false;
    private Boolean embarazo = false;
    private String medicamentosActuales;

    private Boolean enfermedadesInfectocontagiosas = false;
    private Boolean asmaEpoc = false;
    private Boolean epilepsia = false;
    private Boolean enfermedadRenalHepatica = false;
    private Boolean osteoporosisBifosfonatos = false;
    private Boolean trastornosTiroideos = false;
    private Boolean fiebreReumatica = false;
    private String cirugiasHospitalizaciones;
    private Boolean transfusionesSanguineas = false;
    private Boolean enfermedadesControladas = true;
    private String medicamentosPrevios;

    // Antecedentes Heredofamiliares (AHF)
    private Boolean ahfDiabetes = false;
    private Boolean ahfHipertension = false;
    private Boolean ahfCardiopatias = false;
    private Boolean ahfCancer = false;
    private Boolean ahfCoagulopatias = false;
    private String ahfObservaciones;

    // Antecedentes Personales No Patológicos (APNP) y Hábitos
    private Boolean tabaquismo = false;
    private Boolean alcoholismo = false;
    private Boolean otrasSustancias = false;
    private String frecuenciaCepillado;
    private Boolean usaHiloDental = false;
    private Boolean bruxismo = false;
    private Integer embarazoSemanas;
    private Boolean lactancia = false;

    // Antecedentes Estomatológicos
    private String motivoConsultaInicial;
    private String ultimaVisitaDental;
    private Boolean sangradoEncias = false;
    private Boolean sensibilidadDental = false;
    private Boolean dolorAtm = false;
    private String reaccionesAdversasDentales;

    @ToString.Exclude
    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paciente_id")
    private Paciente paciente;

    @ToString.Exclude
    @OneToOne(mappedBy = "expedienteClinico", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Odontograma odontograma;

    @ToString.Exclude
    @OneToMany(mappedBy = "expedienteClinico", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<EvolucionTratamiento> evoluciones;
}
