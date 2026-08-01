package com.medisalud.config;

import com.medisalud.entity.Medico;
import com.medisalud.repository.MedicoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DatosInicialesConfig {

    @Bean
    CommandLineRunner cargarMedicos(MedicoRepository medicoRepository) {
        return args -> {
            if (medicoRepository.count() == 0) {
                medicoRepository.save(Medico.builder()
                        .nombreCompleto("Dra. María González")
                        .especialidad("Cardiología")
                        .telefono("555-1001")
                        .email("maria.gonzalez@medisalud.com")
                        .build());
                medicoRepository.save(Medico.builder()
                        .nombreCompleto("Dr. Carlos Ruiz")
                        .especialidad("Pediatría")
                        .telefono("555-1002")
                        .email("carlos.ruiz@medisalud.com")
                        .build());
                medicoRepository.save(Medico.builder()
                        .nombreCompleto("Dra. Ana López")
                        .especialidad("Dermatología")
                        .telefono("555-1003")
                        .email("ana.lopez@medisalud.com")
                        .build());
            }
        };
    }
}
