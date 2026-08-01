package com.medisalud.services;

import com.medisalud.dto.FranjaDisponibleResponse;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface DisponibilidadService {
    List<FranjaDisponibleResponse> consultar(UUID medicoId, LocalDate fechaInicio, LocalDate fechaFin);
}
