package com.medisalud.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Schema(description = "Nueva fecha y hora para una cita")
public record ReprogramacionRequest(
        @NotNull @Schema(example = "2026-08-03T10:00:00") LocalDateTime nuevaFechaHora
) {}
