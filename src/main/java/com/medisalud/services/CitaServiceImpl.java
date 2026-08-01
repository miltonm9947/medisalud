package com.medisalud.services;

import com.medisalud.dto.CitaRequest;
import com.medisalud.dto.CitaResponse;
import com.medisalud.dto.FranjaDisponibleResponse;
import com.medisalud.dto.ReprogramacionRequest;
import com.medisalud.entity.Cita;
import com.medisalud.entity.EstadoCita;
import com.medisalud.entity.Medico;
import com.medisalud.entity.Paciente;
import com.medisalud.exception.ConflictoException;
import com.medisalud.exception.RecursoNoEncontradoException;
import com.medisalud.exception.ReglaNegocioException;
import com.medisalud.mapper.CitaMapper;
import com.medisalud.repository.CitaRepository;
import com.medisalud.repository.MedicoRepository;
import com.medisalud.repository.PacienteRepository;
import com.medisalud.utilities.CalendarioFestivosUtil;
import com.medisalud.utilities.FechaHoraUtil;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class CitaServiceImpl implements CitaService {

    private final CitaRepository citaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;
    private final CitaMapper citaMapper;
    private final PenalizacionService penalizacionService;
    private final DisponibilidadService disponibilidadService;

    public CitaServiceImpl(
            CitaRepository citaRepository,
            PacienteRepository pacienteRepository,
            MedicoRepository medicoRepository,
            CitaMapper citaMapper,
            PenalizacionService penalizacionService,
            DisponibilidadService disponibilidadService) {
        this.citaRepository = citaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
        this.citaMapper = citaMapper;
        this.penalizacionService = penalizacionService;
        this.disponibilidadService = disponibilidadService;
    }

    @Override
    @Transactional
    @CacheEvict(value = "citas", allEntries = true)
    public CitaResponse reservar(CitaRequest request) {
        Paciente paciente = obtenerPaciente(request.pacienteId());
        Medico medico = obtenerMedico(request.medicoId());
        validarReserva(paciente, medico, request.fechaHora());

        Cita cita = Cita.builder()
                .paciente(paciente)
                .medico(medico)
                .fechaHora(request.fechaHora())
                .estado(EstadoCita.PROGRAMADA)
                .build();

        return citaMapper.toResponse(citaRepository.save(cita));
    }

    @Override
    @Transactional(readOnly = true)
    public CitaResponse obtener(UUID id) {
        return citaMapper.toResponse(obtenerCita(id));
    }

    @Override
    @Transactional
    @CacheEvict(value = "citas", allEntries = true)
    public CitaResponse cancelar(UUID id) {
        Cita cita = obtenerCita(id);
        if (cita.getEstado() != EstadoCita.PROGRAMADA) {
            throw new ReglaNegocioException("Solo se pueden cancelar citas programadas.");
        }

        LocalDateTime ahora = LocalDateTime.now();
        cita.setEstado(EstadoCita.CANCELADA);
        cita.setFechaCancelacion(ahora);
        penalizacionService.registrar(cita.getPaciente(), cita);

        return citaMapper.toResponse(citaRepository.save(cita));
    }

    @Override
    @Transactional
    @CacheEvict(value = "citas", allEntries = true)
    public CitaResponse reprogramar(UUID id, ReprogramacionRequest request) {
        Cita cita = obtenerCita(id);
        if (cita.getEstado() != EstadoCita.PROGRAMADA) {
            throw new ReglaNegocioException("Solo se pueden reprogramar citas programadas.");
        }

        validarReserva(cita.getPaciente(), cita.getMedico(), request.nuevaFechaHora());

        LocalDateTime ahora = LocalDateTime.now();
        cita.setEstado(EstadoCita.CANCELADA);
        cita.setFechaCancelacion(ahora);
        penalizacionService.registrar(cita.getPaciente(), cita);
        citaRepository.save(cita);

        Cita nuevaCita = Cita.builder()
                .paciente(cita.getPaciente())
                .medico(cita.getMedico())
                .fechaHora(request.nuevaFechaHora())
                .estado(EstadoCita.PROGRAMADA)
                .build();

        return citaMapper.toResponse(citaRepository.save(nuevaCita));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CitaResponse> listar(
            UUID medicoId, UUID pacienteId, EstadoCita estado, LocalDate fechaInicio, LocalDate fechaFin) {

        if (fechaInicio != null && fechaFin != null && fechaInicio.isAfter(fechaFin)) {
            throw new IllegalArgumentException("La fechaInicio no puede ser posterior a fechaFin.");
        }

        LocalDate inicioReal = fechaInicio != null ? fechaInicio : LocalDate.of(1900, 1, 1);
        LocalDate finReal = fechaFin != null ? fechaFin : LocalDate.of(2999, 12, 31);
        LocalDateTime inicio = inicioReal.atStartOfDay();
        LocalDateTime fin = finReal.plusDays(1).atStartOfDay().minusNanos(1);

        List<Cita> citas;

        if (medicoId != null && pacienteId != null && estado != null) {
            citas = citaRepository.findByPacienteIdAndMedicoIdAndFechaHoraBetweenAndEstado(
                    pacienteId, medicoId, inicio, fin, estado);
        } else if (medicoId != null && pacienteId != null) {
            citas = citaRepository.findByPacienteIdAndMedicoIdAndFechaHoraBetween(
                    pacienteId, medicoId, inicio, fin);
        } else if (medicoId != null && estado != null) {
            citas = citaRepository.findByMedicoIdAndFechaHoraBetweenAndEstado(
                    medicoId, inicio, fin, estado);
        } else if (pacienteId != null && estado != null) {
            citas = citaRepository.findByPacienteIdAndFechaHoraBetweenAndEstado(
                    pacienteId, inicio, fin, estado);
        } else if (medicoId != null) {
            citas = citaRepository.findByMedicoIdAndFechaHoraBetweenAndEstadoIn(
                    medicoId, inicio, fin, List.of(EstadoCita.PROGRAMADA, EstadoCita.CANCELADA, EstadoCita.ATENDIDA));
        } else if (pacienteId != null) {
            citas = citaRepository.findByPacienteIdAndFechaHoraBetweenAndEstadoIn(
                    pacienteId, inicio, fin, List.of(EstadoCita.PROGRAMADA, EstadoCita.CANCELADA, EstadoCita.ATENDIDA));
        } else if (estado != null) {
            citas = citaRepository.findByFechaHoraBetween(inicio, fin).stream()
                    .filter(cita -> cita.getEstado() == estado)
                    .toList();
        } else {
            citas = citaRepository.findByFechaHoraBetween(inicio, fin);
        }

        return citas.stream().map(citaMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<FranjaDisponibleResponse> consultarDisponibilidad(
            UUID medicoId, LocalDate fechaInicio, LocalDate fechaFin) {
        return disponibilidadService.consultar(medicoId, fechaInicio, fechaFin);
    }

    private void validarReserva(Paciente paciente, Medico medico, LocalDateTime fechaHora) {
        if (fechaHora.isBefore(LocalDateTime.now())) {
            throw new ReglaNegocioException("No se pueden reservar citas en el pasado.");
        }

        FechaHoraUtil.validarFranjaAtencion(
                fechaHora,
                CalendarioFestivosUtil.festivosColombia(fechaHora.getYear()));

        if (penalizacionService.estaBloqueado(paciente.getId())) {
            throw new ConflictoException("El paciente está bloqueado por tres o más penalizaciones en los últimos 30 días.");
        }

        if (citaRepository.existsByMedicoIdAndFechaHoraAndEstado(
                medico.getId(), fechaHora, EstadoCita.PROGRAMADA)) {
            throw new ConflictoException("El médico ya tiene una cita programada en esa franja.");
        }

        if (citaRepository.existsByPacienteIdAndMedicoIdAndFechaHoraAndEstado(
                paciente.getId(), medico.getId(), fechaHora, EstadoCita.PROGRAMADA)) {
            throw new ConflictoException("El paciente ya tiene una cita con ese médico en esa franja.");
        }
    }

    private Paciente obtenerPaciente(UUID id) {
        return pacienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el paciente con id " + id));
    }

    private Medico obtenerMedico(UUID id) {
        return medicoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el médico con id " + id));
    }

    private Cita obtenerCita(UUID id) {
        return citaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la cita con id " + id));
    }
}
