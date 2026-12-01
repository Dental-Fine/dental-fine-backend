package com.DentalFine.Dental_Fine_BackEnd.service;

import com.DentalFine.Dental_Fine_BackEnd.dto.requests.EvolucionAgregarRequest;
import com.DentalFine.Dental_Fine_BackEnd.dto.requests.OdontogramaActualizarRequest;
import com.DentalFine.Dental_Fine_BackEnd.dto.requests.SaludGeneralRequest;
import com.DentalFine.Dental_Fine_BackEnd.dto.responses.EvolucionTratamientoDTO;
import com.DentalFine.Dental_Fine_BackEnd.models.Cita;
import com.DentalFine.Dental_Fine_BackEnd.models.Dentista;
import com.DentalFine.Dental_Fine_BackEnd.models.EvolucionTratamiento;
import com.DentalFine.Dental_Fine_BackEnd.models.ExpedienteClinico;
import com.DentalFine.Dental_Fine_BackEnd.models.Odontograma;
import com.DentalFine.Dental_Fine_BackEnd.models.Paciente;
import com.DentalFine.Dental_Fine_BackEnd.repository.CitaRepository;
import com.DentalFine.Dental_Fine_BackEnd.repository.DentistaRepository;
import com.DentalFine.Dental_Fine_BackEnd.repository.EvolucionTratamientoRepository;
import com.DentalFine.Dental_Fine_BackEnd.repository.ExpedienteClinicoRepository;
import com.DentalFine.Dental_Fine_BackEnd.repository.OdontogramaRepository;
import com.DentalFine.Dental_Fine_BackEnd.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;

@Service
public class ExpedienteClinicoService {

    @Autowired
    private ExpedienteClinicoRepository expedienteRepository;
    @Autowired
    private OdontogramaRepository odontogramaRepository;
    @Autowired
    private EvolucionTratamientoRepository evolucionRepository;
    @Autowired
    private CitaRepository citaRepository;
    @Autowired
    private PacienteRepository pacienteRepository;
    @Autowired
    private DentistaRepository dentistaRepository;

    @Transactional
    public ExpedienteClinico obtenerPorPacienteId(Long pacienteId) {
        ExpedienteClinico expediente = expedienteRepository.findByPacienteId(pacienteId)
                .orElseGet(() -> {
                    Paciente paciente = pacienteRepository.findById(pacienteId)
                            .orElseThrow(() -> new IllegalArgumentException("Paciente no encontrado"));
                    return crearExpediente(paciente);
                });

        inicializarColecciones(expediente);
        return expediente;
    }

    @Transactional
    public ExpedienteClinico crearExpediente(Paciente paciente) {
        ExpedienteClinico nuevo = new ExpedienteClinico();
        nuevo.setPaciente(paciente);
        nuevo.setAlergias("Ninguna");
        nuevo.setEnfermedadesCronicas("Ninguna");
        nuevo.setTipoSanguineo("O+");
        nuevo.setFechaCreacion(LocalDate.now());

        nuevo = expedienteRepository.save(nuevo);

        Odontograma od = new Odontograma();
        od.setExpedienteClinico(nuevo);
        od.setEstadoDientes(new HashMap<>());
        od = odontogramaRepository.save(od);

        nuevo.setOdontograma(od);
        return nuevo;
    }

    @Transactional
    public Odontograma actualizarOdontograma(Long expedienteId, OdontogramaActualizarRequest request) {
        ExpedienteClinico exp = expedienteRepository.findById(expedienteId)
                .orElseThrow(() -> new IllegalArgumentException("Expediente no encontrado"));

        Odontograma od = exp.getOdontograma();
        if (od == null) {
            od = new Odontograma();
            od.setExpedienteClinico(exp);
            od.setEstadoDientes(new HashMap<>());
        }

        if (request.estadoDientes() != null) {
            od.setEstadoDientes(request.estadoDientes());
        }
        if (request.bolsaPeriodontal() != null) {
            od.setBolsaPeriodontal(request.bolsaPeriodontal());
        }
        if (request.gingivitis() != null) {
            od.setGingivitis(request.gingivitis());
        }
        if (request.observacionesPeriodontales() != null) {
            od.setObservacionesPeriodontales(request.observacionesPeriodontales());
        }
        return odontogramaRepository.save(od);
    }

    @Transactional
    public EvolucionTratamientoDTO agregarEvolucion(Long expedienteId, EvolucionAgregarRequest request) {
        ExpedienteClinico exp = expedienteRepository.findById(expedienteId)
                .orElseThrow(() -> new IllegalArgumentException("Expediente no encontrado con ID: " + expedienteId));

        Cita cita = null;
        if (request.citaId() != null) {
            cita = citaRepository.findById(request.citaId()).orElse(null);
        }

        Dentista dentista = null;
        if (request.dentistaId() != null) {
            dentista = dentistaRepository.findById(request.dentistaId()).orElse(null);
        }

        EvolucionTratamiento ev = new EvolucionTratamiento();
        ev.setExpedienteClinico(exp);
        ev.setCita(cita);
        ev.setDentista(dentista);
        ev.setNotasClinicas(request.notasClinicas());
        ev.setPiezaDental(request.piezaDental());
        ev.setProcedimiento(request.procedimiento());
        ev.setFechaRegistro(request.fechaRegistro() != null ? request.fechaRegistro() : LocalDate.now());

        // Signos Vitales / Somatometría y Diagnóstico CIE-10
        ev.setTaSistolica(request.taSistolica());
        ev.setTaDiastolica(request.taDiastolica());
        ev.setGlucosa(request.glucosa());
        ev.setFrecuenciaCardiaca(request.frecuenciaCardiaca());
        ev.setTemperatura(request.temperatura());
        ev.setPeso(request.peso());
        ev.setTalla(request.talla());
        ev.setDiagnosticoCie10(request.diagnosticoCie10());
        ev.setOcasionServicio(request.ocasionServicio());

        EvolucionTratamiento guardada = evolucionRepository.save(ev);
        return mapToDTO(guardada);
    }

    @Transactional(readOnly = true)
    public List<EvolucionTratamientoDTO> listarEvoluciones(Long expedienteId) {
        if (!expedienteRepository.existsById(expedienteId)) {
            throw new IllegalArgumentException("Expediente no encontrado con ID: " + expedienteId);
        }
        return evolucionRepository.findByExpedienteClinicoIdOrderByFechaRegistroDescIdDesc(expedienteId)
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    private EvolucionTratamientoDTO mapToDTO(EvolucionTratamiento ev) {
        return new EvolucionTratamientoDTO(
                ev.getId(),
                ev.getExpedienteClinico() != null ? ev.getExpedienteClinico().getId() : null,
                ev.getCita() != null ? ev.getCita().getId() : null,
                ev.getDentista() != null ? ev.getDentista().getId() : null,
                ev.getDentista() != null ? ev.getDentista().getNombre() : null,
                ev.getNotasClinicas(),
                ev.getPiezaDental(),
                ev.getProcedimiento(),
                ev.getFechaRegistro(),
                ev.getTaSistolica(),
                ev.getTaDiastolica(),
                ev.getGlucosa(),
                ev.getFrecuenciaCardiaca(),
                ev.getTemperatura(),
                ev.getPeso(),
                ev.getTalla(),
                ev.getDiagnosticoCie10(),
                ev.getOcasionServicio()
        );
    }

    @Transactional
    public ExpedienteClinico actualizarSaludGeneral(Long pacienteId, SaludGeneralRequest request) {
        Paciente paciente = pacienteRepository.findById(pacienteId)
                .orElseThrow(() -> new IllegalArgumentException("Paciente no encontrado"));

        // 1. Actualizar Ficha de Identificación del Paciente si se reciben
        if (request.fechaNacimiento() != null) paciente.setFechaNacimiento(request.fechaNacimiento());
        if (request.sexo() != null) paciente.setSexo(request.sexo());
        if (request.direccion() != null) paciente.setDireccion(request.direccion());
        if (request.contactoEmergenciaNombre() != null) paciente.setContactoEmergenciaNombre(request.contactoEmergenciaNombre());
        if (request.contactoEmergenciaTelefono() != null) paciente.setContactoEmergenciaTelefono(request.contactoEmergenciaTelefono());
        pacienteRepository.save(paciente);

        // 2. Obtener o crear expediente clínico
        ExpedienteClinico expediente = expedienteRepository.findByPacienteId(pacienteId)
                .orElseGet(() -> crearExpediente(paciente));

        // 3. Antecedentes generales y Personales Patológicos (APP)
        if (request.alergias() != null) expediente.setAlergias(request.alergias());
        if (request.enfermedadesCronicas() != null) expediente.setEnfermedadesCronicas(request.enfermedadesCronicas());
        if (request.tipoSanguineo() != null) expediente.setTipoSanguineo(request.tipoSanguineo());
        if (request.alergiaAnestesia() != null) expediente.setAlergiaAnestesia(request.alergiaAnestesia());
        if (request.alergiaLatex() != null) expediente.setAlergiaLatex(request.alergiaLatex());
        if (request.hipertension() != null) expediente.setHipertension(request.hipertension());
        if (request.diabetes() != null) expediente.setDiabetes(request.diabetes());
        if (request.cardiopatias() != null) expediente.setCardiopatias(request.cardiopatias());
        if (request.problemasCoagulacion() != null) expediente.setProblemasCoagulacion(request.problemasCoagulacion());
        if (request.embarazo() != null) expediente.setEmbarazo(request.embarazo());
        if (request.medicamentosActuales() != null) expediente.setMedicamentosActuales(request.medicamentosActuales());

        if (request.enfermedadesInfectocontagiosas() != null) expediente.setEnfermedadesInfectocontagiosas(request.enfermedadesInfectocontagiosas());
        if (request.asmaEpoc() != null) expediente.setAsmaEpoc(request.asmaEpoc());
        if (request.epilepsia() != null) expediente.setEpilepsia(request.epilepsia());
        if (request.enfermedadRenalHepatica() != null) expediente.setEnfermedadRenalHepatica(request.enfermedadRenalHepatica());
        if (request.osteoporosisBifosfonatos() != null) expediente.setOsteoporosisBifosfonatos(request.osteoporosisBifosfonatos());
        if (request.trastornosTiroideos() != null) expediente.setTrastornosTiroideos(request.trastornosTiroideos());
        if (request.fiebreReumatica() != null) expediente.setFiebreReumatica(request.fiebreReumatica());
        if (request.cirugiasHospitalizaciones() != null) expediente.setCirugiasHospitalizaciones(request.cirugiasHospitalizaciones());
        if (request.transfusionesSanguineas() != null) expediente.setTransfusionesSanguineas(request.transfusionesSanguineas());
        if (request.enfermedadesControladas() != null) expediente.setEnfermedadesControladas(request.enfermedadesControladas());
        if (request.medicamentosPrevios() != null) expediente.setMedicamentosPrevios(request.medicamentosPrevios());

        // 4. Antecedentes Heredofamiliares (AHF)
        if (request.ahfDiabetes() != null) expediente.setAhfDiabetes(request.ahfDiabetes());
        if (request.ahfHipertension() != null) expediente.setAhfHipertension(request.ahfHipertension());
        if (request.ahfCardiopatias() != null) expediente.setAhfCardiopatias(request.ahfCardiopatias());
        if (request.ahfCancer() != null) expediente.setAhfCancer(request.ahfCancer());
        if (request.ahfCoagulopatias() != null) expediente.setAhfCoagulopatias(request.ahfCoagulopatias());
        if (request.ahfObservaciones() != null) expediente.setAhfObservaciones(request.ahfObservaciones());

        // 5. Antecedentes Personales No Patológicos (APNP) y Hábitos
        if (request.tabaquismo() != null) expediente.setTabaquismo(request.tabaquismo());
        if (request.alcoholismo() != null) expediente.setAlcoholismo(request.alcoholismo());
        if (request.otrasSustancias() != null) expediente.setOtrasSustancias(request.otrasSustancias());
        if (request.frecuenciaCepillado() != null) expediente.setFrecuenciaCepillado(request.frecuenciaCepillado());
        if (request.usaHiloDental() != null) expediente.setUsaHiloDental(request.usaHiloDental());
        if (request.bruxismo() != null) expediente.setBruxismo(request.bruxismo());
        if (request.embarazoSemanas() != null) expediente.setEmbarazoSemanas(request.embarazoSemanas());
        if (request.lactancia() != null) expediente.setLactancia(request.lactancia());

        // 6. Antecedentes Estomatológicos
        if (request.motivoConsultaInicial() != null) expediente.setMotivoConsultaInicial(request.motivoConsultaInicial());
        if (request.ultimaVisitaDental() != null) expediente.setUltimaVisitaDental(request.ultimaVisitaDental());
        if (request.sangradoEncias() != null) expediente.setSangradoEncias(request.sangradoEncias());
        if (request.sensibilidadDental() != null) expediente.setSensibilidadDental(request.sensibilidadDental());
        if (request.dolorAtm() != null) expediente.setDolorAtm(request.dolorAtm());
        if (request.reaccionesAdversasDentales() != null) expediente.setReaccionesAdversasDentales(request.reaccionesAdversasDentales());

        expediente = expedienteRepository.save(expediente);
        inicializarColecciones(expediente);
        return expediente;
    }

    private void inicializarColecciones(ExpedienteClinico expediente) {
        if (expediente != null) {
            org.hibernate.Hibernate.initialize(expediente.getEvoluciones());
            if (expediente.getOdontograma() != null) {
                org.hibernate.Hibernate.initialize(expediente.getOdontograma());
                org.hibernate.Hibernate.initialize(expediente.getOdontograma().getEstadoDientes());
            }
        }
    }
}
