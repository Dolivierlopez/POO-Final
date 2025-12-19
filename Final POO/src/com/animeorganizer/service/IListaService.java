package com.animeorganizer.service;

import com.animeorganizer.exception.PersistenciaException;
import com.animeorganizer.model.ListaPersonalizada;
import java.util.List;

public interface IListaService {
    void crearLista(String nombre) throws PersistenciaException;
    void eliminarLista(String nombre) throws PersistenciaException;
    List<ListaPersonalizada> listarListas() throws PersistenciaException;
    void agregarAnimeALista(String nombreLista, String tituloAnime) throws PersistenciaException;
    void quitarAnimeDeLista(String nombreLista, String tituloAnime) throws PersistenciaException;
}
