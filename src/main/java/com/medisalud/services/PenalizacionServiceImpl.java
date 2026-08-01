package com.medisalud.services;

import com.medisalud.entity.Cita;
import com.medisalud.entity.Paciente;
import com.medisalud.entity.Penalizacion;
import com.medisalud.repository.PenalizacionRepository;
import com.medisalud.utilities.FechaHoraUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PenalizacionServiceImpl implements PenalizacionService {

    private final PenalizacionRepository penalizacionRepository;

    public PenalizacionServiceImpl(PenalizacionRepository penalizacionRepository) {
        this.penalizacionRepository = penalizacionRepository;
    }

    @Override
    @Transactional
    public void registrar(Paciente paciente, Cita cita) {
        LocalDateTime ahora = LocalDateTime.now();
        if (FechaHoraUtil.esCancelacionTardia(cita.getFechaHora(), ahora)) {
            penalizacionRepository.save(Penalizacion.builder()
                    .paciente(paciente)
                    .cita(cita)
                    .fecha(ahora)
                    .build());
        }
    }

    @Override
    @Transactional(readOnly = true)
    public boolean estaBloqueado(UUID pacienteId) {
        LocalDateTime limite = LocalDateTime.now().minusDays(30);
        return penalizacionRepository.countByPacienteIdAndFechaGreaterThanEqual(pacienteId, limite) >= 3;
    }
}
