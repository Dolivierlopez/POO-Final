package com.animeorganizer.repository;

import com.animeorganizer.exception.PersistenciaException;
import com.animeorganizer.model.Anime;
import java.util.List;
import java.util.Optional;

public interface IAnimeRepository {
    void guardar(Anime anime) throws PersistenciaException;
    void actualizar(Anime anime) throws PersistenciaException;
    void eliminar(String titulo) throws PersistenciaException;
    Optional<Anime> buscarPorTitulo(String titulo) throws PersistenciaException;
    List<Anime> listarTodos() throws PersistenciaException;
    void guardarTodo(List<Anime> animes) throws PersistenciaException;
}
