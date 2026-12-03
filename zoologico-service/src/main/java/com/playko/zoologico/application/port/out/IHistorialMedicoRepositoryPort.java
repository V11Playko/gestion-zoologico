package com.playko.zoologico.application.port.out;

import com.playko.zoologico.domain.model.HistorialMedico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/** Puerto de salida: persistencia del historial médico. */
public interface IHistorialMedicoRepositoryPort {
    HistorialMedico guardar(HistorialMedico historial);
    Page<HistorialMedico> listarPorAnimal(Long animalId, Pageable pageable);
    Optional<HistorialMedico> buscarPorId(Long id);
    void eliminar(Long id);

    /** IDs de animales que tienen al menos una REVISION desde la fecha dada. */
    List<Long> findAnimalIdsConRevisionDesde(LocalDate fecha);
}
