package com.DentalFine.Dental_Fine_BackEnd.dto.requests;

import java.time.LocalDate;

public record SaludGeneralRequest(
        String alergias,
        String enfermedadesCronicas,
        String tipoSanguineo,

        // Antecedentes Personales Patológicos (APP)
        Boolean alergiaAnestesia,
        Boolean alergiaLatex,
        Boolean hipertension,
        Boolean diabetes,
        Boolean cardiopatias,
        Boolean problemasCoagulacion,
        Boolean embarazo,
        String medicamentosActuales,
        Boolean enfermedadesInfectocontagiosas,
        Boolean asmaEpoc,
        Boolean epilepsia,
        Boolean enfermedadRenalHepatica,
        Boolean osteoporosisBifosfonatos,
        Boolean trastornosTiroideos,
        Boolean fiebreReumatica,
        String cirugiasHospitalizaciones,
        Boolean transfusionesSanguineas,
        Boolean enfermedadesControladas,
        String medicamentosPrevios,

        // Antecedentes Heredofamiliares (AHF)
        Boolean ahfDiabetes,
        Boolean ahfHipertension,
        Boolean ahfCardiopatias,
        Boolean ahfCancer,
        Boolean ahfCoagulopatias,
        String ahfObservaciones,

        // Antecedentes Personales No Patológicos (APNP) y Hábitos
        Boolean tabaquismo,
        Boolean alcoholismo,
        Boolean otrasSustancias,
        String frecuenciaCepillado,
        Boolean usaHiloDental,
        Boolean bruxismo,
        Integer embarazoSemanas,
        Boolean lactancia,

        // Antecedentes Estomatológicos
        String motivoConsultaInicial,
        String ultimaVisitaDental,
        Boolean sangradoEncias,
        Boolean sensibilidadDental,
        Boolean dolorAtm,
        String reaccionesAdversasDentales,

        // Ficha de Identificación
        LocalDate fechaNacimiento,
        String sexo,
        String direccion,
        String contactoEmergenciaNombre,
        String contactoEmergenciaTelefono
) {
}
