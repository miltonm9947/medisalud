package com.medisalud.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.UUID;

@Schema(description = "Datos para reservar una cita")
public record CitaRequest(
        @NotNull @Schema(example = "1") UUID pacienteId,
        @NotNull @Schema(example = "123e4567-e89b-12d3-a456-426614174000") UUID medicoId,
        @NotNull @Schema(example = "2026-08-03T08:30:00") LocalDateTime fechaHora
) {}
