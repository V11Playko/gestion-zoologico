package com.playko.zoologico.infrastructure.adapter.out.persistence.mapper;

import com.playko.zoologico.domain.model.HistorialMedico;
import com.playko.zoologico.infrastructure.adapter.out.persistence.HistorialMedicoEntity;

public class HistorialMedicoEntityMapper {

    private HistorialMedicoEntityMapper() {}

    public static HistorialMedico toDomain(HistorialMedicoEntity entity) {
        return new HistorialMedico(
                entity.getId(),
                entity.getAnimalId(),
                entity.getFecha(),
                entity.getTipo(),
                entity.getDescripcion(),
                entity.getVeterinario(),
                entity.isDeleted()
        );
    }

    public static HistorialMedicoEntity toEntity(HistorialMedico domain) {
        HistorialMedicoEntity entity = new HistorialMedicoEntity();
        entity.setId(domain.getId());
        entity.setAnimalId(domain.getAnimalId());
        entity.setFecha(domain.getFecha());
        entity.setTipo(domain.getTipo());
        entity.setDescripcion(domain.getDescripcion());
        entity.setVeterinario(domain.getVeterinario());
        return entity;
    }
}
