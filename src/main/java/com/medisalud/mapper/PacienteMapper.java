package com.medisalud.mapper;

import com.medisalud.dto.PacienteRequest;
import com.medisalud.dto.PacienteResponse;
import com.medisalud.entity.Paciente;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PacienteMapper {
    Paciente toEntity(PacienteRequest request);
    PacienteResponse toResponse(Paciente entity);
}
