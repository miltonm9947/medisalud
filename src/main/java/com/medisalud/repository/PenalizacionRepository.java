package com.medisalud.repository;

import com.medisalud.entity.Penalizacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.UUID;

public interface PenalizacionRepository extends JpaRepository<Penalizacion, Long> {
    long countByPacienteIdAndFechaGreaterThanEqual(UUID pacienteId, LocalDateTime fecha);
}
