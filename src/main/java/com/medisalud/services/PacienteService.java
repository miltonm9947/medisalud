package com.medisalud.services;

import com.medisalud.dto.PacienteRequest;
import com.medisalud.dto.PacienteResponse;

import java.util.List;
import java.util.UUID;

public interface PacienteService {
    PacienteResponse registrar(PacienteRequest request);
    PacienteResponse obtener(UUID id);
    List<PacienteResponse> listar();
}
