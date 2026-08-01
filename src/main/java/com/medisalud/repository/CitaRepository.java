package com.medisalud.repository;

import com.medisalud.entity.Cita;
import com.medisalud.entity.EstadoCita;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface CitaRepository extends JpaRepository<Cita, UUID> {

    boolean existsByMedicoIdAndFechaHoraAndEstado(UUID medicoId, LocalDateTime fechaHora, EstadoCita estado);

    boolean existsByPacienteIdAndMedicoIdAndFechaHoraAndEstado(
            UUID pacienteId, UUID medicoId, LocalDateTime fechaHora, EstadoCita estado);

    List<Cita> findByMedicoIdAndFechaHoraBetweenAndEstado(
            UUID medicoId, LocalDateTime inicio, LocalDateTime fin, EstadoCita estado);

    List<Cita> findByMedicoIdAndPacienteIdAndEstado(
            UUID medicoId, UUID pacienteId, EstadoCita estado);

    List<Cita> findByPacienteIdAndMedicoIdAndFechaHoraBetweenAndEstado(
            UUID pacienteId, UUID medicoId, LocalDateTime inicio, LocalDateTime fin, EstadoCita estado);

    List<Cita> findByPacienteIdAndMedicoIdAndFechaHoraBetween(
            UUID pacienteId, UUID medicoId, LocalDateTime inicio, LocalDateTime fin);

    List<Cita> findByPacienteIdAndFechaHoraBetweenAndEstado(
            UUID pacienteId, LocalDateTime inicio, LocalDateTime fin, EstadoCita estado);

    List<Cita> findByMedicoIdAndFechaHoraBetweenAndEstadoIn(
            UUID medicoId, LocalDateTime inicio, LocalDateTime fin, Collection<EstadoCita> estados);

    List<Cita> findByPacienteIdAndFechaHoraBetweenAndEstadoIn(
            UUID pacienteId, LocalDateTime inicio, LocalDateTime fin, Collection<EstadoCita> estados);

    List<Cita> findByMedicoIdAndEstado(UUID medicoId, EstadoCita estado);

    List<Cita> findByPacienteIdAndEstado(UUID pacienteId, EstadoCita estado);

    List<Cita> findByEstado(EstadoCita estado);

    List<Cita> findByFechaHoraBetween(LocalDateTime inicio, LocalDateTime fin);
}
