package com.medisalud.mapper;

import com.medisalud.dto.PacienteRequest;
import com.medisalud.dto.PacienteResponse;
import com.medisalud.entity.Paciente;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PacienteMapper {
    @Mapping(target = "id", ignore = true)
    Paciente toEntity(PacienteRequest request);
    PacienteResponse toResponse(Paciente entity);
}
