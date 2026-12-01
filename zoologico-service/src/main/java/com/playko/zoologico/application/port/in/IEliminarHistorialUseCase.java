package com.playko.zoologico.application.port.in;

/** Elimina (soft delete) un registro del historial médico. */
public interface IEliminarHistorialUseCase {
    void eliminar(Long historialId);
}
