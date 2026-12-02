package com.playko.zoologico.infrastructure.config;

import com.playko.zoologico.application.port.out.IAnimalRepositoryPort;
import com.playko.zoologico.application.port.out.IHistorialMedicoRepositoryPort;
import com.playko.zoologico.application.service.HistorialMedicoService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HistorialMedicoConfig {

    @Bean
    public HistorialMedicoService historialMedicoService(
            IHistorialMedicoRepositoryPort historialRepo,
            IAnimalRepositoryPort animalRepo) {
        return new HistorialMedicoService(historialRepo, animalRepo);
    }
}
