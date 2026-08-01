package com.medisalud.services;

import com.medisalud.dto.PacienteRequest;
import com.medisalud.dto.PacienteResponse;
import com.medisalud.entity.Paciente;
import com.medisalud.exception.ConflictoException;
import com.medisalud.mapper.PacienteMapper;
import com.medisalud.repository.PacienteRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class PacienteServiceImplTest {

    @Test
    void debeRechazarDocumentoDuplicado() {
        PacienteRepository repository = mock(PacienteRepository.class);
        PacienteMapper mapper = mock(PacienteMapper.class);
        when(repository.existsByDocumento("12345678")).thenReturn(true);

        PacienteServiceImpl service = new PacienteServiceImpl(repository, mapper);

        assertThrows(ConflictoException.class, () ->
                service.registrar(new PacienteRequest("Juan Pérez", "12345678", "3001234567", "juan@email.com", null)));
        verify(repository, never()).save(any(Paciente.class));
    }
}
