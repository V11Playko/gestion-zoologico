package com.playko.zoologico.infrastructure.adapter.in.web.mapper;

import com.playko.zoologico.domain.model.HistorialMedico;
import com.playko.zoologico.infrastructure.adapter.in.web.dto.HistorialMedicoResponse;
import com.playko.zoologico.infrastructure.adapter.in.web.dto.RegistrarHistorialRequest;

public class HistorialMedicoMapper {

    private HistorialMedicoMapper() {}

    public static HistorialMedico toDomain(RegistrarHistorialRequest request) {
        HistorialMedico domain = new HistorialMedico();
        domain.setFecha(request.getFecha());
        domain.setTipo(request.getTipo());
        domain.setDescripcion(request.getDescripcion());
        domain.setVeterinario(request.getVeterinario());
        return domain;
    }

    public static HistorialMedicoResponse toResponse(HistorialMedico domain) {
        return new HistorialMedicoResponse(
                domain.getId(),
                domain.getAnimalId(),
                domain.getFecha(),
                domain.getTipo(),
                domain.getDescripcion(),
                domain.getVeterinario()
        );
    }
}
