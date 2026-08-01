package com.medisalud.services;

import com.medisalud.dto.MedicoRequest;
import com.medisalud.dto.MedicoResponse;
import com.medisalud.entity.Medico;
import com.medisalud.exception.RecursoNoEncontradoException;
import com.medisalud.mapper.MedicoMapper;
import com.medisalud.repository.MedicoRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class MedicoServiceImpl implements MedicoService {

    private final MedicoRepository medicoRepository;
    private final MedicoMapper medicoMapper;

    public MedicoServiceImpl(MedicoRepository medicoRepository, MedicoMapper medicoMapper) {
        this.medicoRepository = medicoRepository;
        this.medicoMapper = medicoMapper;
    }

    @Override
    @Transactional
    @CacheEvict(value = "medicos", allEntries = true)
    public MedicoResponse registrar(MedicoRequest request) {
        Medico medico = medicoRepository.save(medicoMapper.toEntity(request));
        return medicoMapper.toResponse(medico);
    }

    @Override
    @Transactional(readOnly = true)
    @Cacheable(value = "medicos", key = "#id")
    public MedicoResponse obtener(UUID id) {
        return medicoRepository.findById(id)
                .map(medicoMapper::toResponse)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el médico con id " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MedicoResponse> listar() {
        return medicoRepository.findAll().stream().map(medicoMapper::toResponse).toList();
    }
}
