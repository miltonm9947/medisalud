package com.medisalud.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Datos para registrar un médico")
public record MedicoRequest(
        @Schema(example = "Dra. María González")
        @NotBlank @Size(min = 3, max = 100) String nombreCompleto,
        @Schema(example = "Cardiología")
        @NotBlank @Size(max = 100) String especialidad,
        @Schema(example = "555-1001")
        @Pattern(regexp = "^[0-9+()\\- ]{7,30}$") String telefono,
        @Schema(example = "maria.gonzalez@medisalud.com")
        @Email @Size(max = 150) String email
) {}
