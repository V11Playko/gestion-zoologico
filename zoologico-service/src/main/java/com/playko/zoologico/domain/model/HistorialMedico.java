package com.playko.zoologico.domain.model;

import java.time.LocalDate;

public class HistorialMedico {

    private Long id;
    private Long animalId;
    private LocalDate fecha;
    private TipoEvento tipo;
    private String descripcion;
    private String veterinario;
    private boolean eliminado;

    public HistorialMedico() {}

    public HistorialMedico(Long id, Long animalId, LocalDate fecha, TipoEvento tipo,
                           String descripcion, String veterinario, boolean eliminado) {
        this.id = id;
        this.animalId = animalId;
        this.fecha = fecha;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.veterinario = veterinario;
        this.eliminado = eliminado;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getAnimalId() { return animalId; }
    public void setAnimalId(Long animalId) { this.animalId = animalId; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public TipoEvento getTipo() { return tipo; }
    public void setTipo(TipoEvento tipo) { this.tipo = tipo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getVeterinario() { return veterinario; }
    public void setVeterinario(String veterinario) { this.veterinario = veterinario; }

    public boolean isEliminado() { return eliminado; }
    public void setEliminado(boolean eliminado) { this.eliminado = eliminado; }
}
