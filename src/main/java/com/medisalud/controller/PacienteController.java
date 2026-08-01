package com.medisalud.controller;

import com.medisalud.dto.PacienteRequest;
import com.medisalud.dto.PacienteResponse;
import com.medisalud.services.PacienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/pacientes")
@Tag(name = "Pacientes", description = "Registro y consulta de pacientes")
public class PacienteController {

    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar un paciente")
    public PacienteResponse registrar(@Valid @RequestBody PacienteRequest request) {
        return pacienteService.registrar(request);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar un paciente")
    public PacienteResponse obtener(@PathVariable UUID id) {
        return pacienteService.obtener(id);
    }

    @GetMapping
    @Operation(summary = "Listar pacientes")
    public List<PacienteResponse> listar() {
        return pacienteService.listar();
    }
}
