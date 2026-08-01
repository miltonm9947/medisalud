package com.medisalud.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.util.UUID;

@Schema(description = "Información de un paciente")
public record PacienteResponse(
        UUID id,
        String nombreCompleto,
        String documento,
        String telefono,
        String email,
        LocalDate fechaNacimiento
) {}
