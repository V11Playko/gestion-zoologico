package com.playko.zoologico.infrastructure.adapter.out.persistence;

import com.playko.zoologico.application.port.out.IHistorialMedicoRepositoryPort;
import com.playko.zoologico.domain.model.HistorialMedico;
import com.playko.zoologico.domain.model.TipoEvento;
import com.playko.zoologico.infrastructure.adapter.out.persistence.mapper.HistorialMedicoEntityMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Component
public class HistorialMedicoRepositoryAdapter implements IHistorialMedicoRepositoryPort {

    private final IHistorialMedicoJpaRepository jpaRepository;

    public HistorialMedicoRepositoryAdapter(IHistorialMedicoJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public HistorialMedico guardar(HistorialMedico historial) {
        HistorialMedicoEntity saved = jpaRepository.save(HistorialMedicoEntityMapper.toEntity(historial));
        return HistorialMedicoEntityMapper.toDomain(saved);
    }

    @Override
    public Page<HistorialMedico> listarPorAnimal(Long animalId, Pageable pageable) {
        return jpaRepository.findByAnimalId(animalId, pageable)
                .map(HistorialMedicoEntityMapper::toDomain);
    }

    @Override
    public Optional<HistorialMedico> buscarPorId(Long id) {
        return jpaRepository.findById(id)
                .map(HistorialMedicoEntityMapper::toDomain);
    }

    @Override
    public void eliminar(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public List<Long> findAnimalIdsConRevisionDesde(LocalDate fecha) {
        return jpaRepository.findAnimalIdsConTipoDesde(TipoEvento.REVISION, fecha);
    }
}
