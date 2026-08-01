package com.medisalud.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@Schema(description = "Datos para registrar un paciente")
public record PacienteRequest(
        @Schema(example = "Juan Pérez")
        @NotBlank @Size(min = 3, max = 100) String nombreCompleto,
        @Schema(example = "12345678")
        @NotBlank @Size(min = 7, max = 50) String documento,
        @Schema(example = "3001234567")
        @NotBlank @Pattern(regexp = "^[0-9+()\\- ]{7,30}$") String telefono,
        @Schema(example = "juan.perez@email.com")
        @NotBlank @Email @Size(max = 150) String email,
        @Schema(example = "1995-05-20")
        @PastOrPresent LocalDate fechaNacimiento
) {}
