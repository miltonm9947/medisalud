package com.medisalud.services;

import com.medisalud.dto.PacienteRequest;
import com.medisalud.dto.PacienteResponse;
import com.medisalud.entity.Paciente;
import com.medisalud.exception.ConflictoException;
import com.medisalud.exception.RecursoNoEncontradoException;
import com.medisalud.mapper.PacienteMapper;
import com.medisalud.repository.PacienteRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class PacienteServiceImpl implements PacienteService {

    private final PacienteRepository pacienteRepository;
    private final PacienteMapper pacienteMapper;

    public PacienteServiceImpl(PacienteRepository pacienteRepository, PacienteMapper pacienteMapper) {
        this.pacienteRepository = pacienteRepository;
        this.pacienteMapper = pacienteMapper;
    }

    @Override
    @Transactional
    @CacheEvict(value = "pacientes", allEntries = true)
    public PacienteResponse registrar(PacienteRequest request) {
        if (pacienteRepository.existsByDocumento(request.documento())) {
            throw new ConflictoException("Ya existe un paciente con el documento indicado.");
        }
        Paciente paciente = pacienteRepository.save(pacienteMapper.toEntity(request));
        return pacienteMapper.toResponse(paciente);
    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable(value = "pacientes", key = "#id")
    public PacienteResponse obtener(UUID id) {
        return pacienteRepository.findById(id)
                .map(pacienteMapper::toResponse)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el paciente con id " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PacienteResponse> listar() {
        return pacienteRepository.findAll().stream().map(pacienteMapper::toResponse).toList();
    }
}
