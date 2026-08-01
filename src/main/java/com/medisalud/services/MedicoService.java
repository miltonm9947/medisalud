package com.medisalud.services;

import com.medisalud.dto.MedicoRequest;
import com.medisalud.dto.MedicoResponse;

import java.util.List;
import java.util.UUID;

public interface MedicoService {
    MedicoResponse registrar(MedicoRequest request);
    MedicoResponse obtener(UUID id);
    List<MedicoResponse> listar();
}
