-- =============================================================================
-- Migración V10: Historia Clínica Odontológica Estándar (APP, AHF, APNP, Estomatológicos),
--                Pre-triaje en Citas Online, Signos Vitales/CIE-10 en Evoluciones
--                e Indicadores Periodontales en Odontograma.
-- Validación clínica: Médico ITSUR + Entrevistas Odontólogos + Referencia IMSS ECE.
-- =============================================================================

-- 1. Pre-triaje clínico en agendamiento de citas (Motivo, síntomas, evolución y medicación previa)
ALTER TABLE cita ADD COLUMN IF NOT EXISTS motivo_consulta VARCHAR(100);
ALTER TABLE cita ADD COLUMN IF NOT EXISTS signos_sintomas TEXT;
ALTER TABLE cita ADD COLUMN IF NOT EXISTS tiempo_evolucion VARCHAR(100);
ALTER TABLE cita ADD COLUMN IF NOT EXISTS medicamentos_tomados TEXT;
ALTER TABLE cita ADD COLUMN IF NOT EXISTS ayudo_medicamento BOOLEAN;

-- 2. Ampliación de Historia Clínica en expediente_clinico
-- 2.1 Antecedentes Personales Patológicos (APP)
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS enfermedades_infectocontagiosas BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS asma_epoc BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS epilepsia BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS enfermedad_renal_hepatica BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS osteoporosis_bifosfonatos BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS trastornos_tiroideos BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS fiebre_reumatica BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS cirugias_hospitalizaciones TEXT;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS transfusiones_sanguineas BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS enfermedades_controladas BOOLEAN DEFAULT TRUE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS medicamentos_previos TEXT;

-- 2.2 Antecedentes Heredofamiliares (AHF)
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS ahf_diabetes BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS ahf_hipertension BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS ahf_cardiopatias BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS ahf_cancer BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS ahf_coagulopatias BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS ahf_observaciones TEXT;

-- 2.3 Antecedentes Personales No Patológicos (APNP) y Hábitos
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS tabaquismo BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS alcoholismo BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS otras_sustancias BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS frecuencia_cepillado VARCHAR(50);
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS usa_hilo_dental BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS bruxismo BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS embarazo_semanas INTEGER;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS lactancia BOOLEAN DEFAULT FALSE;

-- 2.4 Antecedentes Estomatológicos
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS motivo_consulta_inicial TEXT;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS ultima_visita_dental VARCHAR(100);
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS sangrado_encias BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS sensibilidad_dental BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS dolor_atm BOOLEAN DEFAULT FALSE;
ALTER TABLE expediente_clinico ADD COLUMN IF NOT EXISTS reacciones_adversas_dentales TEXT;

-- 3. Signos Vitales (Somatometría) y Diagnóstico CIE-10 en Notas de Evolución
ALTER TABLE evolucion_tratamiento ADD COLUMN IF NOT EXISTS ta_sistolica INTEGER;
ALTER TABLE evolucion_tratamiento ADD COLUMN IF NOT EXISTS ta_diastolica INTEGER;
ALTER TABLE evolucion_tratamiento ADD COLUMN IF NOT EXISTS glucosa INTEGER;
ALTER TABLE evolucion_tratamiento ADD COLUMN IF NOT EXISTS frecuencia_cardiaca INTEGER;
ALTER TABLE evolucion_tratamiento ADD COLUMN IF NOT EXISTS temperatura DOUBLE PRECISION;
ALTER TABLE evolucion_tratamiento ADD COLUMN IF NOT EXISTS peso DOUBLE PRECISION;
ALTER TABLE evolucion_tratamiento ADD COLUMN IF NOT EXISTS talla DOUBLE PRECISION;
ALTER TABLE evolucion_tratamiento ADD COLUMN IF NOT EXISTS diagnostico_cie10 VARCHAR(150);
ALTER TABLE evolucion_tratamiento ADD COLUMN IF NOT EXISTS ocasion_servicio VARCHAR(30);

-- 4. Indicadores Periodontales en Odontograma (Referencia IMSS ECE)
ALTER TABLE odontograma ADD COLUMN IF NOT EXISTS bolsa_periodontal BOOLEAN DEFAULT FALSE;
ALTER TABLE odontograma ADD COLUMN IF NOT EXISTS gingivitis BOOLEAN DEFAULT FALSE;
ALTER TABLE odontograma ADD COLUMN IF NOT EXISTS observaciones_periodontales TEXT;
