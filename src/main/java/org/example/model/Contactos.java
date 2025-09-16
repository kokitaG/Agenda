package org.example.model;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Contactos {
    private final UUID id; // Ahora el ID es final para que no pueda ser cambiado
    private String nombre;
    private String telefono;
    private List<Categoria> categorias;
    private OffsetDateTime createdAt;

    // Constructor completo para usar cuando se lee de la base de datos
    public Contactos(UUID id, String nombre, String telefono, List<Categoria> categorias, OffsetDateTime createdAt) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.categorias = (categorias != null) ? categorias : new ArrayList<>();
        this.createdAt = createdAt;
    }

    // Constructor para crear nuevos contactos, generando un ID y fecha de creación
    public Contactos(String nombre, String telefono, List<Categoria> categorias) {
        this(UUID.randomUUID(), nombre, telefono, categorias, OffsetDateTime.now());
    }

    // Constructor simplificado para la ingesta de datos
    public Contactos(String nombre, String telefono) {
        this(nombre, telefono, new ArrayList<>());
    }

    // --- Getters ---
    // El getter del ID es el único que necesitas para obtener su valor
    public UUID getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public String getTelefono() {
        return telefono;
    }
    public List<Categoria> getCategorias() {
        return categorias;
    }
    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    // --- Setters (Solo para campos que pueden cambiar) ---
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public void setCategorias(List<Categoria> categorias) {
        this.categorias = categorias;
    }
    // El setter para createdAt no es necesario, ya que la base de datos lo maneja
    // El setter para el ID se ha eliminado, ya que el ID no debería cambiar

    @Override
    public String toString() {
        return "Contactos{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", telefono='" + telefono + '\'' +
                ", categorias=" + categorias +
                ", createdAt=" + createdAt +
                '}';
    }
}