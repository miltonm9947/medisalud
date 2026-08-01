package com.medisalud.dto;

import com.medisalud.entity.EstadoCita;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.UUID;

@Schema(description = "Información de una cita")
public record CitaResponse(
        UUID id,
        UUID pacienteId,
        String pacienteNombre,
        UUID medicoId,
        String medicoNombre,
        String especialidad,
        LocalDateTime fechaHora,
        EstadoCita estado,
        LocalDateTime fechaCancelacion
) {}
