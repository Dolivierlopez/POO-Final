package com.animeorganizer.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ListaPersonalizada implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private ArrayList<Anime> animes;

    public ListaPersonalizada(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la lista no puede ser nulo o vacío.");
        }
        this.nombre = nombre;
        this.animes = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public List<Anime> getAnimes() {
        return new ArrayList<>(animes);
    }

    public void agregarAnime(Anime anime) {
        if (!animes.contains(anime)) {
            animes.add(anime);
        }
    }

    public void quitarAnime(Anime anime) {
        animes.remove(anime);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ListaPersonalizada that = (ListaPersonalizada) o;
        return nombre.equalsIgnoreCase(that.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre.toLowerCase());
    }

    @Override
    public String toString() {
        return nombre;
    }
}
