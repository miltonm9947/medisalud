package com.medisalud.services;

import com.medisalud.dto.CitaRequest;
import com.medisalud.dto.CitaResponse;
import com.medisalud.entity.*;
import com.medisalud.exception.ConflictoException;
import com.medisalud.mapper.CitaMapper;
import com.medisalud.repository.CitaRepository;
import com.medisalud.repository.MedicoRepository;
import com.medisalud.repository.PacienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CitaServiceImplTest {

    private CitaRepository citaRepository;
    private PacienteRepository pacienteRepository;
    private MedicoRepository medicoRepository;
    private CitaMapper citaMapper;
    private PenalizacionService penalizacionService;
    private DisponibilidadService disponibilidadService;
    private CitaServiceImpl service;

    private final UUID medicoId = UUID.fromString("6b2d9a6e-9b0a-4e52-8d13-cccf2f1c9c40");
    private final UUID pacienteId = UUID.fromString("d4248155-e446-4bcb-a805-b544354d4d21");

    @BeforeEach
    void preparar() {
        citaRepository = mock(CitaRepository.class);
        pacienteRepository = mock(PacienteRepository.class);
        medicoRepository = mock(MedicoRepository.class);
        citaMapper = mock(CitaMapper.class);
        penalizacionService = mock(PenalizacionService.class);
        disponibilidadService = mock(DisponibilidadService.class);

        service = new CitaServiceImpl(
                citaRepository,
                pacienteRepository,
                medicoRepository,
                citaMapper,
                penalizacionService,
                disponibilidadService
        );
    }

    @Test
    void debeReservarCitaDisponible() {
        Paciente paciente = Paciente.builder()
                .id(pacienteId)
                .nombreCompleto("Juan Pérez")
                .build();

        Medico medico = Medico.builder()
                .id(medicoId)
                .nombreCompleto("Dra. María González")
                .especialidad("Cardiología")
                .build();

        LocalDateTime fecha = LocalDateTime.of(2026, 8, 10, 9, 0);

        when(pacienteRepository.findById(pacienteId))
                .thenReturn(Optional.of(paciente));

        when(medicoRepository.findById(medicoId))
                .thenReturn(Optional.of(medico));

        when(penalizacionService.estaBloqueado(pacienteId))
                .thenReturn(false);

        when(citaRepository.existsByMedicoIdAndFechaHoraAndEstado(
                medicoId,
                fecha,
                EstadoCita.PROGRAMADA
        )).thenReturn(false);

        when(citaRepository.existsByPacienteIdAndMedicoIdAndFechaHoraAndEstado(
                pacienteId,
                medicoId,
                fecha,
                EstadoCita.PROGRAMADA
        )).thenReturn(false);

        when(citaRepository.save(any(Cita.class)))
                .thenAnswer(invocacion -> invocacion.getArgument(0));

        when(citaMapper.toResponse(any(Cita.class)))
                .thenReturn(
                        new CitaResponse(
                                UUID.fromString("d4248155-e446-4bcb-a805-b544354d4d21"),
                                pacienteId,
                                "Juan Pérez",
                                medicoId,
                                "Dra. María González",
                                "Cardiología",
                                fecha,
                                EstadoCita.PROGRAMADA,
                                null
                        )
                );

        CitaResponse response = service.reservar(
                new CitaRequest(
                        pacienteId,
                        medicoId,
                        fecha
                )
        );

        assertEquals(EstadoCita.PROGRAMADA, response.estado());

        verify(citaRepository).save(any(Cita.class));
    }

    @Test
    void debeRechazarHorarioOcupado() {
        Paciente paciente = Paciente.builder()
                .id(pacienteId)
                .build();

        Medico medico = Medico.builder()
                .id(medicoId)
                .build();

        LocalDateTime fecha = LocalDateTime.of(2026, 8, 10, 9, 0);

        when(pacienteRepository.findById(pacienteId))
                .thenReturn(Optional.of(paciente));

        when(medicoRepository.findById(medicoId))
                .thenReturn(Optional.of(medico));

        when(penalizacionService.estaBloqueado(pacienteId))
                .thenReturn(false);

        when(citaRepository.existsByMedicoIdAndFechaHoraAndEstado(
                medicoId,
                fecha,
                EstadoCita.PROGRAMADA
        )).thenReturn(true);

        assertThrows(
                ConflictoException.class,
                () -> service.reservar(
                        new CitaRequest(
                                pacienteId,
                                medicoId,
                                fecha
                        )
                )
        );
    }
}