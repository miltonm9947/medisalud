package com.medisalud.mapper;

import com.medisalud.dto.CitaResponse;
import com.medisalud.entity.Cita;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CitaMapper {

    @Mapping(target = "pacienteId", source = "paciente.id")
    @Mapping(target = "pacienteNombre", source = "paciente.nombreCompleto")
    @Mapping(target = "medicoId", source = "medico.id")
    @Mapping(target = "medicoNombre", source = "medico.nombreCompleto")
    @Mapping(target = "especialidad", source = "medico.especialidad")
    CitaResponse toResponse(Cita entity);
}
