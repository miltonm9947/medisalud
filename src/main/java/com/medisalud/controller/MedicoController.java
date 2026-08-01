package com.medisalud.controller;

import com.medisalud.dto.MedicoRequest;
import com.medisalud.dto.MedicoResponse;
import com.medisalud.services.MedicoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/medicos")
@Tag(name = "Médicos", description = "Registro y consulta de médicos")
public class MedicoController {

    private final MedicoService medicoService;

    public MedicoController(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar un médico")
    public MedicoResponse registrar(@Valid @RequestBody MedicoRequest request) {
        return medicoService.registrar(request);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar un médico")
    public MedicoResponse obtener(@PathVariable UUID id) {
        return medicoService.obtener(id);
    }

    @GetMapping
    @Operation(summary = "Listar médicos")
    public List<MedicoResponse> listar() {
        return medicoService.listar();
    }
}
