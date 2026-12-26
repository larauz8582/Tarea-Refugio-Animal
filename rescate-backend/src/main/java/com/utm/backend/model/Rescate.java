package com.utm.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDate;

/**
 * Entidad JPA que representa un registro de rescate de animal.
 */
@Entity
@Table(name = "rescates")
public class Rescate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Título corto del caso de rescate
    @NotBlank(message = "El título del rescate es obligatorio")
    @Column(nullable = false)
    private String titulo;

    // Descripción detallada del estado o lugar del hallazgo
    @NotBlank(message = "La descripción es obligatoria")
    @Column(nullable = false, length = 1000)
    private String descripcion;

    // Especie o categoría del animal rescatado
    @NotBlank(message = "La categoría es obligatoria")
    @Pattern(
        regexp = "Perro|Gato|Silvestre",
        message = "La categoría debe ser: Perro, Gato o Silvestre"
    )
    @Column(nullable = false)
    private String categoria;

    // Nivel de prioridad de atención del rescate
    @NotBlank(message = "La urgencia es obligatoria")
    @Pattern(
        regexp = "Alta|Media|Baja",
        message = "La urgencia debe ser: Alta, Media o Baja"
    )
    @Column(nullable = false)
    private String urgencia;

    // Fecha en la que se realizó el rescate
    @NotNull(message = "La fecha de rescate es obligatoria")
    @Column(nullable = false)
    private LocalDate fechaRescate;

    // Fecha opcional en la que el animal fue adoptado o dado de alta
    private LocalDate fechaAdopcion;

    // Estado actual del caso (valor por defecto: "Rescatado")
    @NotBlank(message = "El estado es obligatorio")
    @Pattern(
        regexp = "Rescatado|En Tratamiento|En Adopción|Adoptado",
        message = "El estado debe ser: Rescatado, En Tratamiento, En Adopción o Adoptado"
    )
    @Column(nullable = false)
    private String estado = "Rescatado";

    // Constructor vacío requerido por JPA
    public Rescate() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getUrgencia() {
        return urgencia;
    }

    public void setUrgencia(String urgencia) {
        this.urgencia = urgencia;
    }

    public LocalDate getFechaRescate() {
        return fechaRescate;
    }

    public void setFechaRescate(LocalDate fechaRescate) {
        this.fechaRescate = fechaRescate;
    }

    public LocalDate getFechaAdopcion() {
        return fechaAdopcion;
    }

    public void setFechaAdopcion(LocalDate fechaAdopcion) {
        this.fechaAdopcion = fechaAdopcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
