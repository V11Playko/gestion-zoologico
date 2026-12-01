package com.playko.zoologico.infrastructure.adapter.out.persistence;

import com.playko.zoologico.domain.model.TipoEvento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface IHistorialMedicoJpaRepository extends JpaRepository<HistorialMedicoEntity, Long> {

    Page<HistorialMedicoEntity> findByAnimalId(Long animalId, Pageable pageable);

    @Query("SELECT DISTINCT h.animalId FROM HistorialMedicoEntity h WHERE h.tipo = :tipo AND h.fecha >= :desde")
    List<Long> findAnimalIdsConTipoDesde(@Param("tipo") TipoEvento tipo,
                                         @Param("desde") LocalDate desde);
}
