package com.medisalud.repository;

import com.medisalud.entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PacienteRepository extends JpaRepository<Paciente, UUID> {
    boolean existsByDocumento(String documento);
    Optional<Paciente> findByDocumento(String documento);
}
