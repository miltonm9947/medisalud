package com.medisalud.mapper;

import com.medisalud.dto.MedicoRequest;
import com.medisalud.dto.MedicoResponse;
import com.medisalud.entity.Medico;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MedicoMapper {
    Medico toEntity(MedicoRequest request);
    MedicoResponse toResponse(Medico entity);
}
