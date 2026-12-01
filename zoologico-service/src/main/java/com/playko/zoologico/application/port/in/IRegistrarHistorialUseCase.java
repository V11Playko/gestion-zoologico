package com.playko.zoologico.application.port.in;

import com.playko.zoologico.domain.model.HistorialMedico;

/** Registra un evento médico para un animal. */
public interface IRegistrarHistorialUseCase {
    HistorialMedico registrar(Long animalId, HistorialMedico historial);
}
