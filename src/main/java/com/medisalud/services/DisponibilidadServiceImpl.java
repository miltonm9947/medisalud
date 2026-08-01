package com.medisalud.services;

import com.medisalud.dto.FranjaDisponibleResponse;
import com.medisalud.entity.Cita;
import com.medisalud.entity.EstadoCita;
import com.medisalud.exception.RecursoNoEncontradoException;
import com.medisalud.repository.CitaRepository;
import com.medisalud.repository.MedicoRepository;
import com.medisalud.utilities.CalendarioFestivosUtil;
import com.medisalud.utilities.GeneradorFranjasUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
public class DisponibilidadServiceImpl implements DisponibilidadService {

    private final CitaRepository citaRepository;
    private final MedicoRepository medicoRepository;

    public DisponibilidadServiceImpl(CitaRepository citaRepository, MedicoRepository medicoRepository) {
        this.citaRepository = citaRepository;
        this.medicoRepository = medicoRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<FranjaDisponibleResponse> consultar(UUID medicoId, LocalDate fechaInicio, LocalDate fechaFin) {
        if (!medicoRepository.existsById(medicoId)) {
            throw new RecursoNoEncontradoException("No existe el médico con id " + medicoId);
        }
        if (fechaInicio.isAfter(fechaFin)) {
            throw new IllegalArgumentException("La fechaInicio no puede ser posterior a fechaFin.");
        }

        Set<LocalDate> festivos = CalendarioFestivosUtil.festivosColombia(fechaInicio.getYear());
        if (fechaFin.getYear() != fechaInicio.getYear()) {
            for (int anio = fechaInicio.getYear() + 1; anio <= fechaFin.getYear(); anio++) {
                festivos.addAll(CalendarioFestivosUtil.festivosColombia(anio));
            }
        }

        LocalDateTime inicio = fechaInicio.atStartOfDay();
        LocalDateTime fin = fechaFin.plusDays(1).atStartOfDay().minusNanos(1);

        List<Cita> ocupadas = citaRepository.findByMedicoIdAndFechaHoraBetweenAndEstado(
                medicoId, inicio, fin, EstadoCita.PROGRAMADA);

        Set<LocalDateTime> horasOcupadas = ocupadas.stream()
                .map(Cita::getFechaHora)
                .collect(java.util.stream.Collectors.toSet());

        return GeneradorFranjasUtil.generar(fechaInicio, fechaFin, festivos).stream()
                .filter(franja -> !horasOcupadas.contains(franja.inicio()))
                .toList();
    }
}
