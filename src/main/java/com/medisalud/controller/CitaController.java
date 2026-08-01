package com.medisalud.controller;

import com.medisalud.dto.CitaRequest;
import com.medisalud.dto.CitaResponse;
import com.medisalud.dto.FranjaDisponibleResponse;
import com.medisalud.dto.ReprogramacionRequest;
import com.medisalud.entity.EstadoCita;
import com.medisalud.services.CitaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/citas")
@Tag(name = "Citas", description = "Reserva, disponibilidad, cancelación y reprogramación")
public class CitaController {

    private final CitaService citaService;

    public CitaController(CitaService citaService) {
        this.citaService = citaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Reservar una cita")
    public CitaResponse reservar(@Valid @RequestBody CitaRequest request) {
        return citaService.reservar(request);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar una cita")
    public CitaResponse obtener(@PathVariable UUID id) {
        return citaService.obtener(id);
    }

    @PatchMapping("/{id}/cancelar")
    @Operation(summary = "Cancelar una cita")
    public CitaResponse cancelar(@PathVariable UUID id) {
        return citaService.cancelar(id);
    }

    @PatchMapping("/{id}/reprogramar")
    @Operation(summary = "Reprogramar una cita")
    public CitaResponse reprogramar(
            @PathVariable UUID id,
            @Valid @RequestBody ReprogramacionRequest request) {
        return citaService.reprogramar(id, request);
    }

    @GetMapping
    @Operation(summary = "Listar citas con filtros opcionales")
    public List<CitaResponse> listar(
            @RequestParam(required = false) UUID medicoId,
            @RequestParam(required = false) UUID pacienteId,
            @RequestParam(required = false) EstadoCita estado,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin) {
        return citaService.listar(medicoId, pacienteId, estado, fechaInicio, fechaFin);
    }

    @GetMapping("/disponibilidad")
    @Operation(summary = "Consultar franjas disponibles de un médico")
    public List<FranjaDisponibleResponse> disponibilidad(
            @Parameter(description = "Identificador del médico", required = true)
            @RequestParam UUID medicoId,
            @Parameter(description = "Fecha inicial en formato yyyy-MM-dd", required = true)
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @Parameter(description = "Fecha final en formato yyyy-MM-dd", required = true)
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin) {
        return citaService.consultarDisponibilidad(medicoId, fechaInicio, fechaFin);
    }
}
