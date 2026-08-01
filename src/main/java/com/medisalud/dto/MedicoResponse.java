package com.medisalud.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

@Schema(description = "Información de un médico")
public record MedicoResponse(
        UUID id,
        String nombreCompleto,
        String especialidad,
        String telefono,
        String email
) {}
