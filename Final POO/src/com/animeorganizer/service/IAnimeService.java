package com.animeorganizer.service;

import com.animeorganizer.exception.PersistenciaException;
import com.animeorganizer.exception.ValidacionException;
import com.animeorganizer.model.Anime;
import com.animeorganizer.model.Estado;
import com.animeorganizer.model.Genero;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public interface IAnimeService {
    void agregarAnime(Anime anime) throws ValidacionException, PersistenciaException;
    void modificarAnime(Anime anime) throws ValidacionException, PersistenciaException;
    void eliminarAnime(String titulo) throws PersistenciaException;
    List<Anime> getCatalogo() throws PersistenciaException;
    List<Anime> buscarPorTitulo(String titulo) throws PersistenciaException;
    List<Anime> filtrar(Genero genero, Estado estado, int calificacionMinima, Integer anioDesde, Integer anioHasta) throws PersistenciaException;
    List<Anime> ordenar(Comparator<Anime> comparador) throws PersistenciaException;
    List<Anime> getTopNCalificados(int n) throws PersistenciaException;
    List<Anime> getTopNCalificadosPorGenero(int n, Genero genero) throws PersistenciaException;
    double getPromedioCalificacionesGlobal() throws PersistenciaException;
    double getPromedioCalificacionesPorGenero(Genero genero) throws PersistenciaException;
    Map<Estado, Long> getCantidadAnimePorEstado() throws PersistenciaException;
    List<Genero> getTop3GenerosMasFrecuentes() throws PersistenciaException;
}
