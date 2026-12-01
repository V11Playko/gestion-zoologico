package com.playko.zoologico.application.port.out;

import java.util.List;

/** Puerto de salida: consultas de animal necesarias en la capa de aplicación. */
public interface IAnimalRepositoryPort {
    boolean existePorId(Long id);
    List<Long> findAllIds();
}
