package com.animeorganizer.model;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Anime implements Serializable {
    private static final long serialVersionUID = 1L;

    private String titulo;
    private int anioLanzamiento;
    private String estudio;
    private int cantidadCapitulos;
    private Estado estado;
    private int calificacion;
    private HashSet<Genero> generos;

    public Anime(String titulo, int anioLanzamiento, String estudio, int cantidadCapitulos, Estado estado, int calificacion, Set<Genero> generos) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede ser nulo o vacío.");
        }
        if (anioLanzamiento <= 0) {
            throw new IllegalArgumentException("El año de lanzamiento debe ser un número positivo.");
        }
        if (cantidadCapitulos <= 0) {
            throw new IllegalArgumentException("La cantidad de capítulos debe ser mayor a 0.");
        }
        if (calificacion < 1 || calificacion > 5) {
            throw new IllegalArgumentException("La calificación debe estar entre 1 y 5.");
        }
        this.titulo = titulo;
        this.anioLanzamiento = anioLanzamiento;
        this.estudio = estudio;
        this.cantidadCapitulos = cantidadCapitulos;
        this.estado = estado;
        this.calificacion = calificacion;
        this.generos = new HashSet<>(generos);
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnioLanzamiento() {
        return anioLanzamiento;
    }

    public String getEstudio() {
        return estudio;
    }

    public int getCantidadCapitulos() {
        return cantidadCapitulos;
    }

    public Estado getEstado() {
        return estado;
    }

    public int getCalificacion() {
        return calificacion;
    }

    public Set<Genero> getGeneros() {
        return new HashSet<>(generos);
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede ser nulo o vacío.");
        }
        this.titulo = titulo;
    }

    public void setAnioLanzamiento(int anioLanzamiento) {
        if (anioLanzamiento <= 0) {
            throw new IllegalArgumentException("El año de lanzamiento debe ser un número positivo.");
        }
        this.anioLanzamiento = anioLanzamiento;
    }

    public void setEstudio(String estudio) {
        this.estudio = estudio;
    }

    public void setCantidadCapitulos(int cantidadCapitulos) {
        if (cantidadCapitulos <= 0) {
            throw new IllegalArgumentException("La cantidad de capítulos debe ser mayor a 0.");
        }
        this.cantidadCapitulos = cantidadCapitulos;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public void setCalificacion(int calificacion) {
        if (calificacion < 1 || calificacion > 5) {
            throw new IllegalArgumentException("La calificación debe estar entre 1 y 5.");
        }
        this.calificacion = calificacion;
    }

    public void setGeneros(Set<Genero> generos) {
        this.generos = new HashSet<>(generos);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Anime anime = (Anime) o;
        return titulo.equalsIgnoreCase(anime.titulo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo.toLowerCase());
    }

    @Override
    public String toString() {
        return "Anime{" +
                "titulo='" + titulo + '\'' +
                ", anioLanzamiento=" + anioLanzamiento +
                ", estudio='" + estudio + '\'' +
                ", cantidadCapitulos=" + cantidadCapitulos +
                ", estado=" + estado +
                ", calificacion=" + calificacion +
                ", generos=" + generos +
                '}';
    }
}
