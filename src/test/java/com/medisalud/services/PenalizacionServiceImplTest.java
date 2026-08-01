package com.medisalud.services;

import com.medisalud.entity.Cita;
import com.medisalud.entity.Paciente;
import com.medisalud.repository.PenalizacionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PenalizacionServiceImplTest {

    private PenalizacionRepository repository;
    private PenalizacionServiceImpl service;

    @BeforeEach
    void preparar() {
        repository = mock(PenalizacionRepository.class);
        service = new PenalizacionServiceImpl(repository);
    }

    @Test
    void debeRegistrarPenalizacionCuandoCancelacionEsTardia() {
        Paciente paciente = Paciente.builder().id(UUID.fromString("d4248155-e446-4bcb-a805-b544354d4d21")).build();
        Cita cita = Cita.builder()
                .paciente(paciente)
                .fechaHora(LocalDateTime.now().plusMinutes(30))
                .build();

        service.registrar(paciente, cita);

        verify(repository).save(any());
    }

    @Test
    void noDebeRegistrarPenalizacionSiHayMasDeDosHoras() {
        Paciente paciente = Paciente.builder().id(UUID.fromString("d4248155-e446-4bcb-a805-b544354d4d21")).build();
        Cita cita = Cita.builder()
                .paciente(paciente)
                .fechaHora(LocalDateTime.now().plusHours(3))
                .build();

        service.registrar(paciente, cita);

        verify(repository, never()).save(any());
    }

    @Test
    void debeBloquearConTresPenalizaciones() {
        when(repository.countByPacienteIdAndFechaGreaterThanEqual(eq(UUID.fromString("d4248155-e446-4bcb-a805-b544354d4d21")), any())).thenReturn(3L);

        assertTrue(service.estaBloqueado(UUID.fromString("d4248155-e446-4bcb-a805-b544354d4d21")));
    }
}
