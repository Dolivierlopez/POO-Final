package com.animeorganizer.service;

import com.animeorganizer.exception.AnimeYaExistenteException;
import com.animeorganizer.exception.PersistenciaException;
import com.animeorganizer.exception.ValidacionException;
import com.animeorganizer.model.Anime;
import com.animeorganizer.model.Estado;
import com.animeorganizer.model.Genero;
import com.animeorganizer.repository.IAnimeRepository;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AnimeServiceImpl implements IAnimeService {

    private final IAnimeRepository animeRepository;

    public AnimeServiceImpl(IAnimeRepository animeRepository) {
        this.animeRepository = animeRepository;
    }

    @Override
    public void agregarAnime(Anime anime) throws ValidacionException, PersistenciaException {
        if (animeRepository.buscarPorTitulo(anime.getTitulo()).isPresent()) {
            throw new AnimeYaExistenteException("Ya existe un animé con el título: " + anime.getTitulo());
        }
        animeRepository.guardar(anime);
    }

    @Override
    public void modificarAnime(Anime anime) throws ValidacionException, PersistenciaException {
        if (animeRepository.buscarPorTitulo(anime.getTitulo()).isEmpty()) {
            throw new ValidacionException("No se encontró un animé con el título: " + anime.getTitulo());
        }
        animeRepository.actualizar(anime);
    }

    @Override
    public void eliminarAnime(String titulo) throws PersistenciaException {
        animeRepository.eliminar(titulo);
    }

    @Override
    public List<Anime> getCatalogo() throws PersistenciaException {
        return animeRepository.listarTodos();
    }

    @Override
    public List<Anime> buscarPorTitulo(String titulo) throws PersistenciaException {
        if (titulo == null || titulo.trim().isEmpty()) {
            return getCatalogo();
        }
        return getCatalogo().stream()
                .filter(a -> a.getTitulo().toLowerCase().contains(titulo.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Anime> filtrar(Genero genero, Estado estado, int calificacionMinima, Integer anioDesde, Integer anioHasta) throws PersistenciaException {
        Stream<Anime> stream = getCatalogo().stream();

        if (genero != null) {
            stream = stream.filter(a -> a.getGeneros().contains(genero));
        }
        if (estado != null) {
            stream = stream.filter(a -> a.getEstado() == estado);
        }
        if (calificacionMinima > 0) {
            stream = stream.filter(a -> a.getCalificacion() >= calificacionMinima);
        }
        if (anioDesde != null) {
            stream = stream.filter(a -> a.getAnioLanzamiento() >= anioDesde);
        }
        if (anioHasta != null) {
            stream = stream.filter(a -> a.getAnioLanzamiento() <= anioHasta);
        }

        return stream.collect(Collectors.toList());
    }

    @Override
    public List<Anime> ordenar(Comparator<Anime> comparador) throws PersistenciaException {
        return getCatalogo().stream()
                .sorted(comparador)
                .collect(Collectors.toList());
    }

    @Override
    public List<Anime> getTopNCalificados(int n) throws PersistenciaException {
        return getCatalogo().stream()
                .sorted(Comparator.comparingInt(Anime::getCalificacion).reversed())
                .limit(n)
                .collect(Collectors.toList());
    }

    @Override
    public List<Anime> getTopNCalificadosPorGenero(int n, Genero genero) throws PersistenciaException {
        return getCatalogo().stream()
                .filter(a -> a.getGeneros().contains(genero))
                .sorted(Comparator.comparingInt(Anime::getCalificacion).reversed())
                .limit(n)
                .collect(Collectors.toList());
    }

    @Override
    public double getPromedioCalificacionesGlobal() throws PersistenciaException {
        return getCatalogo().stream()
                .mapToInt(Anime::getCalificacion)
                .average()
                .orElse(0.0);
    }

    @Override
    public Map<Estado, Long> getCantidadAnimePorEstado() throws PersistenciaException {
        return getCatalogo().stream()
                .collect(Collectors.groupingBy(Anime::getEstado, Collectors.counting()));
    }

    @Override
    public double getPromedioCalificacionesPorGenero(Genero genero) throws PersistenciaException {
        return getCatalogo().stream()
                .filter(a -> a.getGeneros().contains(genero))
                .mapToInt(Anime::getCalificacion)
                .average()
                .orElse(0.0);
    }

    @Override
    public List<Genero> getTop3GenerosMasFrecuentes() throws PersistenciaException {
        return getCatalogo().stream()
                .flatMap(a -> a.getGeneros().stream())
                .collect(Collectors.groupingBy(g -> g, Collectors.counting())).entrySet().stream()
                .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))
                .limit(3)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}
