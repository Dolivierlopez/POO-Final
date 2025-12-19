package com.animeorganizer.repository;

import com.animeorganizer.exception.PersistenciaException;
import com.animeorganizer.model.ListaPersonalizada;
import java.util.List;

public interface IListaRepository {
    void guardar(ListaPersonalizada lista) throws PersistenciaException;
    void eliminar(String nombre) throws PersistenciaException;
    List<ListaPersonalizada> listarTodas() throws PersistenciaException;
    void guardarTodo(List<ListaPersonalizada> listas) throws PersistenciaException;
}
