package com.animeorganizer.service;

import com.animeorganizer.exception.PersistenciaException;
import com.animeorganizer.model.Anime;
import com.animeorganizer.model.ListaPersonalizada;
import com.animeorganizer.repository.IAnimeRepository;
import com.animeorganizer.repository.IListaRepository;
import java.util.List;
import java.util.Optional;

public class ListaServiceImpl implements IListaService {

    private final IListaRepository listaRepository;
    private final IAnimeRepository animeRepository;

    public ListaServiceImpl(IListaRepository listaRepository, IAnimeRepository animeRepository) {
        this.listaRepository = listaRepository;
        this.animeRepository = animeRepository;
    }

    @Override
    public void crearLista(String nombre) throws PersistenciaException {
        ListaPersonalizada lista = new ListaPersonalizada(nombre);
        listaRepository.guardar(lista);
    }

    @Override
    public void eliminarLista(String nombre) throws PersistenciaException {
        listaRepository.eliminar(nombre);
    }

    @Override
    public List<ListaPersonalizada> listarListas() throws PersistenciaException {
        return listaRepository.listarTodas();
    }

    @Override
    public void agregarAnimeALista(String nombreLista, String tituloAnime) throws PersistenciaException {
        List<ListaPersonalizada> listas = listaRepository.listarTodas();
        Optional<ListaPersonalizada> opt = listas.stream().filter(l -> l.getNombre().equalsIgnoreCase(nombreLista)).findFirst();
        if (opt.isPresent()) {
            ListaPersonalizada lista = opt.get();
            java.util.Optional<Anime> animeOpt;
            try {
                animeOpt = animeRepository.buscarPorTitulo(tituloAnime);
            } catch (PersistenciaException e) {
                throw e;
            }
            if (animeOpt.isPresent()) {
                lista.agregarAnime(animeOpt.get());
                listaRepository.guardar(lista);
            }
        }
    }

    @Override
    public void quitarAnimeDeLista(String nombreLista, String tituloAnime) throws PersistenciaException {
        List<ListaPersonalizada> listas = listaRepository.listarTodas();
        Optional<ListaPersonalizada> opt = listas.stream().filter(l -> l.getNombre().equalsIgnoreCase(nombreLista)).findFirst();
        if (opt.isPresent()) {
            ListaPersonalizada lista = opt.get();
            lista.getAnimes().stream()
                    .filter(a -> a.getTitulo().equalsIgnoreCase(tituloAnime))
                    .findFirst()
                    .ifPresent(lista::quitarAnime);
            listaRepository.guardar(lista);
        }
    }
}
