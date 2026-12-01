package com.playko.zoologico.application.port.in;

import com.playko.zoologico.domain.model.HistorialMedico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/** Consulta el historial médico de un animal y el indicador de revisiones pendientes. */
public interface IConsultarHistorialUseCase {
    Page<HistorialMedico> consultar(Long animalId, Pageable pageable);

    /** Retorna los IDs de animales sin ninguna REVISION en los últimos 30 días. */
    List<Long> animalesSinRevisionUltimos30Dias();
}
