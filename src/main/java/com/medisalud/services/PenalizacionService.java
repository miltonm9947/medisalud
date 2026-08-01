package com.medisalud.services;

import com.medisalud.entity.Paciente;

import java.util.UUID;

public interface PenalizacionService {
    void registrar(Paciente paciente, com.medisalud.entity.Cita cita);
    boolean estaBloqueado(UUID pacienteId);
}
