package com.playko.zoologico.infrastructure.adapter.in.web.dto;

import com.playko.zoologico.domain.model.TipoEvento;

import java.time.LocalDate;

public class HistorialMedicoResponse {

    private Long id;
    private Long animalId;
    private LocalDate fecha;
    private TipoEvento tipo;
    private String descripcion;
    private String veterinario;

    public HistorialMedicoResponse() {}

    public HistorialMedicoResponse(Long id, Long animalId, LocalDate fecha, TipoEvento tipo,
                                   String descripcion, String veterinario) {
        this.id = id;
        this.animalId = animalId;
        this.fecha = fecha;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.veterinario = veterinario;
    }

    public Long getId() { return id; }
    public Long getAnimalId() { return animalId; }
    public LocalDate getFecha() { return fecha; }
    public TipoEvento getTipo() { return tipo; }
    public String getDescripcion() { return descripcion; }
    public String getVeterinario() { return veterinario; }
}
