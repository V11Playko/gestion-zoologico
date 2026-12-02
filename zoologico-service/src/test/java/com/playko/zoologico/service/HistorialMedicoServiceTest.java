package com.playko.zoologico.service;

import com.playko.zoologico.application.port.out.IAnimalRepositoryPort;
import com.playko.zoologico.application.port.out.IHistorialMedicoRepositoryPort;
import com.playko.zoologico.application.service.HistorialMedicoService;
import com.playko.zoologico.domain.exception.HistorialMedicoNoEncontradoException;
import com.playko.zoologico.domain.model.HistorialMedico;
import com.playko.zoologico.domain.model.TipoEvento;
import com.playko.zoologico.exception.animal.AnimalNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class HistorialMedicoServiceTest {

    @Mock
    private IHistorialMedicoRepositoryPort historialRepo;

    @Mock
    private IAnimalRepositoryPort animalRepo;

    @InjectMocks
    private HistorialMedicoService service;

    private HistorialMedico historial;

    @BeforeEach
    void setUp() {
        historial = new HistorialMedico(1L, 1L, LocalDate.now(),
                TipoEvento.REVISION, "Revisión general", "Dr. Test", false);
    }

    // ── registrar ────────────────────────────────────────────────────────────────

    @Test
    void registrar_exitoso() {
        when(animalRepo.existePorId(1L)).thenReturn(true);
        when(historialRepo.guardar(any())).thenReturn(historial);

        HistorialMedico resultado = service.registrar(1L, historial);

        assertNotNull(resultado);
        assertEquals(TipoEvento.REVISION, resultado.getTipo());
        verify(historialRepo).guardar(any());
    }

    @Test
    void registrar_animalNoExiste_lanzaExcepcion() {
        when(animalRepo.existePorId(99L)).thenReturn(false);

        assertThrows(AnimalNotFoundException.class, () -> service.registrar(99L, historial));
    }

    // ── consultar ────────────────────────────────────────────────────────────────

    @Test
    void consultar_exitoso() {
        PageRequest pageable = PageRequest.of(0, 10);
        when(animalRepo.existePorId(1L)).thenReturn(true);
        when(historialRepo.listarPorAnimal(eq(1L), eq(pageable)))
                .thenReturn(new PageImpl<>(List.of(historial)));

        Page<HistorialMedico> pagina = service.consultar(1L, pageable);

        assertEquals(1, pagina.getTotalElements());
    }

    @Test
    void consultar_animalNoExiste_lanzaExcepcion() {
        when(animalRepo.existePorId(99L)).thenReturn(false);

        assertThrows(AnimalNotFoundException.class,
                () -> service.consultar(99L, PageRequest.of(0, 10)));
    }

    // ── animalesSinRevision ───────────────────────────────────────────────────

    @Test
    void animalesSinRevisionUltimos30Dias_retornaCorrectamente() {
        when(animalRepo.findAllIds()).thenReturn(List.of(1L, 2L, 3L));
        when(historialRepo.findAnimalIdsConRevisionDesde(any())).thenReturn(List.of(1L));

        List<Long> sinRevision = service.animalesSinRevisionUltimos30Dias();

        assertEquals(2, sinRevision.size());
        assertFalse(sinRevision.contains(1L));
        assertTrue(sinRevision.contains(2L));
        assertTrue(sinRevision.contains(3L));
    }

    // ── eliminar ─────────────────────────────────────────────────────────────────

    @Test
    void eliminar_exitoso() {
        when(historialRepo.buscarPorId(1L)).thenReturn(Optional.of(historial));

        service.eliminar(1L);

        verify(historialRepo).eliminar(1L);
    }

    @Test
    void eliminar_noExiste_lanzaExcepcion() {
        when(historialRepo.buscarPorId(99L)).thenReturn(Optional.empty());

        assertThrows(HistorialMedicoNoEncontradoException.class, () -> service.eliminar(99L));
    }
}
