package com.medisalud.services;

import com.medisalud.dto.CitaRequest;
import com.medisalud.dto.CitaResponse;
import com.medisalud.dto.FranjaDisponibleResponse;
import com.medisalud.dto.ReprogramacionRequest;
import com.medisalud.entity.EstadoCita;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface CitaService {
    CitaResponse reservar(CitaRequest request);
    CitaResponse obtener(UUID id);
    CitaResponse cancelar(UUID id);
    CitaResponse reprogramar(UUID id, ReprogramacionRequest request);
    List<CitaResponse> listar(UUID medicoId, UUID pacienteId, EstadoCita estado, LocalDate fechaInicio, LocalDate fechaFin);
    List<FranjaDisponibleResponse> consultarDisponibilidad(UUID medicoId, LocalDate fechaInicio, LocalDate fechaFin);
}
