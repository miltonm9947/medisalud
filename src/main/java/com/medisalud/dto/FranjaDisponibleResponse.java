package com.medisalud.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Franja horaria disponible")
public record FranjaDisponibleResponse(
        LocalDateTime inicio,
        LocalDateTime fin
) {}
