package com.playko.zoologico.infrastructure.adapter.in.web;

import com.playko.zoologico.application.port.in.IConsultarHistorialUseCase;
import com.playko.zoologico.application.port.in.IEliminarHistorialUseCase;
import com.playko.zoologico.application.port.in.IRegistrarHistorialUseCase;
import com.playko.zoologico.domain.model.HistorialMedico;
import com.playko.zoologico.infrastructure.adapter.in.web.dto.HistorialMedicoResponse;
import com.playko.zoologico.infrastructure.adapter.in.web.dto.RegistrarHistorialRequest;
import com.playko.zoologico.infrastructure.adapter.in.web.mapper.HistorialMedicoMapper;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HistorialMedicoController {

    private final IRegistrarHistorialUseCase registrarUseCase;
    private final IConsultarHistorialUseCase consultarUseCase;
    private final IEliminarHistorialUseCase eliminarUseCase;

    public HistorialMedicoController(IRegistrarHistorialUseCase registrarUseCase,
                                     IConsultarHistorialUseCase consultarUseCase,
                                     IEliminarHistorialUseCase eliminarUseCase) {
        this.registrarUseCase = registrarUseCase;
        this.consultarUseCase = consultarUseCase;
        this.eliminarUseCase = eliminarUseCase;
    }

    @PostMapping("/animales/{id}/historial")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_EMPLEADO')")
    public ResponseEntity<HistorialMedicoResponse> registrar(
            @PathVariable Long id,
            @Valid @RequestBody RegistrarHistorialRequest request) {
        HistorialMedico creado = registrarUseCase.registrar(id, HistorialMedicoMapper.toDomain(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(HistorialMedicoMapper.toResponse(creado));
    }

    @GetMapping("/animales/{id}/historial")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_EMPLEADO')")
    public ResponseEntity<Page<HistorialMedicoResponse>> listar(
            @PathVariable Long id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<HistorialMedicoResponse> resultado = consultarUseCase
                .consultar(id, PageRequest.of(page, size))
                .map(HistorialMedicoMapper::toResponse);
        return ResponseEntity.ok(resultado);
    }

    @DeleteMapping("/historial/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        eliminarUseCase.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
