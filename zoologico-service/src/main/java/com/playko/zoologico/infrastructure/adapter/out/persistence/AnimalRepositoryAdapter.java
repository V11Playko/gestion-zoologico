package com.playko.zoologico.infrastructure.adapter.out.persistence;

import com.playko.zoologico.application.port.out.IAnimalRepositoryPort;
import com.playko.zoologico.repository.IAnimalRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AnimalRepositoryAdapter implements IAnimalRepositoryPort {

    private final IAnimalRepository jpaRepository;

    public AnimalRepositoryAdapter(IAnimalRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public boolean existePorId(Long id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public List<Long> findAllIds() {
        return jpaRepository.findAll().stream()
                .map(a -> a.getId())
                .toList();
    }
}
