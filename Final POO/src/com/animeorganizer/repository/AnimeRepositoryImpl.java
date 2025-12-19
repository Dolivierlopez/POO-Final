package com.animeorganizer.repository;

import com.animeorganizer.exception.PersistenciaException;
import com.animeorganizer.model.Anime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AnimeRepositoryImpl extends BaseRepository<Anime> implements IAnimeRepository {

    public AnimeRepositoryImpl(String filePath) {
        super(filePath);
    }

    @Override
    public void guardar(Anime anime) throws PersistenciaException {
        if (items.stream().anyMatch(a -> a.getTitulo().equalsIgnoreCase(anime.getTitulo()))) {
            return; 
        }
        items.add(anime);
        escribirEnArchivo();
    }

    @Override
    public void actualizar(Anime anime) throws PersistenciaException {
        Optional<Anime> existente = items.stream()
                .filter(a -> a.getTitulo().equalsIgnoreCase(anime.getTitulo()))
                .findFirst();
        if (existente.isPresent()) {
            items.remove(existente.get());
            items.add(anime);
            escribirEnArchivo();
        }
    }

    @Override
    public void eliminar(String titulo) throws PersistenciaException {
        items.removeIf(a -> a.getTitulo().equalsIgnoreCase(titulo));
        escribirEnArchivo();
    }

    @Override
    public Optional<Anime> buscarPorTitulo(String titulo) throws PersistenciaException {
        return items.stream()
                .filter(a -> a.getTitulo().equalsIgnoreCase(titulo))
                .findFirst();
    }

    @Override
    public List<Anime> listarTodos() throws PersistenciaException {
        return new ArrayList<>(items);
    }

    @Override
    public void guardarTodo(List<Anime> animes) throws PersistenciaException {
        this.items = animes;
        escribirEnArchivo();
    }
}
