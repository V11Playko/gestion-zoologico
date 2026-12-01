package com.playko.zoologico.application.service;

import com.playko.zoologico.application.port.in.IConsultarHistorialUseCase;
import com.playko.zoologico.application.port.in.IEliminarHistorialUseCase;
import com.playko.zoologico.application.port.in.IRegistrarHistorialUseCase;
import com.playko.zoologico.application.port.out.IAnimalRepositoryPort;
import com.playko.zoologico.application.port.out.IHistorialMedicoRepositoryPort;
import com.playko.zoologico.domain.exception.HistorialMedicoNoEncontradoException;
import com.playko.zoologico.domain.model.HistorialMedico;
import com.playko.zoologico.domain.model.TipoEvento;
import com.playko.zoologico.exception.animal.AnimalNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

public class HistorialMedicoService implements IRegistrarHistorialUseCase,
        IConsultarHistorialUseCase, IEliminarHistorialUseCase {

    private final IHistorialMedicoRepositoryPort historialRepo;
    private final IAnimalRepositoryPort animalRepo;

    public HistorialMedicoService(IHistorialMedicoRepositoryPort historialRepo,
                                  IAnimalRepositoryPort animalRepo) {
        this.historialRepo = historialRepo;
        this.animalRepo = animalRepo;
    }

    @Override
    public HistorialMedico registrar(Long animalId, HistorialMedico historial) {
        if (!animalRepo.existePorId(animalId)) {
            throw new AnimalNotFoundException();
        }
        historial.setAnimalId(animalId);
        return historialRepo.guardar(historial);
    }

    @Override
    public Page<HistorialMedico> consultar(Long animalId, Pageable pageable) {
        if (!animalRepo.existePorId(animalId)) {
            throw new AnimalNotFoundException();
        }
        return historialRepo.listarPorAnimal(animalId, pageable);
    }

    @Override
    public List<Long> animalesSinRevisionUltimos30Dias() {
        LocalDate hace30dias = LocalDate.now().minusDays(30);
        List<Long> conRevision = historialRepo.findAnimalIdsConRevisionDesde(hace30dias);
        return animalRepo.findAllIds().stream()
                .filter(id -> !conRevision.contains(id))
                .toList();
    }

    @Override
    public void eliminar(Long historialId) {
        historialRepo.buscarPorId(historialId)
                .orElseThrow(HistorialMedicoNoEncontradoException::new);
        historialRepo.eliminar(historialId);
    }
}
