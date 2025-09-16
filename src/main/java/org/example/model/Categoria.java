package org.example.model;

import java.util.UUID;

public class Categoria {
    private UUID id;
    private String nombre;

    public Categoria(String nombre) {
        this.id = UUID.randomUUID();
        this.nombre = nombre;
    }

    // Getters y Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}