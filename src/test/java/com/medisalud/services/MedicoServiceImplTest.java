package com.medisalud.services;

import com.medisalud.dto.MedicoRequest;
import com.medisalud.dto.MedicoResponse;
import com.medisalud.entity.Medico;
import com.medisalud.mapper.MedicoMapper;
import com.medisalud.repository.MedicoRepository;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class MedicoServiceImplTest {

    @Test
    void debeRegistrarMedico() {
        MedicoRepository repository = mock(MedicoRepository.class);
        MedicoMapper mapper = mock(MedicoMapper.class);

        UUID medicoId = UUID.fromString(
                "6b2d9a6e-9b0a-4e52-8d13-cccf2f1c9c40"
        );

        Medico medico = Medico.builder()
                .id(medicoId)
                .nombreCompleto("Dra. María González")
                .build();

        when(mapper.toEntity(any())).thenReturn(medico);
        when(repository.save(medico)).thenReturn(medico);

        when(mapper.toResponse(medico)).thenReturn(
                new MedicoResponse(
                        medicoId,
                        "Dra. María González",
                        "Cardiología",
                        null,
                        null
                )
        );

        MedicoServiceImpl service = new MedicoServiceImpl(repository, mapper);

        MedicoResponse response = service.registrar(
                new MedicoRequest(
                        "Dra. María González",
                        "Cardiología",
                        null,
                        null
                )
        );

        assertEquals(medicoId, response.id());
    }
}