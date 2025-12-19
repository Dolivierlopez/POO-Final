package com.animeorganizer.repository;

import com.animeorganizer.exception.PersistenciaException;
import com.animeorganizer.model.ListaPersonalizada;
import java.util.ArrayList;
import java.util.List;

public class ListaRepositoryImpl extends BaseRepository<ListaPersonalizada> implements IListaRepository {

    public ListaRepositoryImpl(String filePath) {
        super(filePath);
    }

    @Override
    public void guardar(ListaPersonalizada lista) throws PersistenciaException {
        items.removeIf(l -> l.getNombre().equalsIgnoreCase(lista.getNombre()));
        items.add(lista);
        escribirEnArchivo();
    }

    @Override
    public void eliminar(String nombre) throws PersistenciaException {
        items.removeIf(l -> l.getNombre().equalsIgnoreCase(nombre));
        escribirEnArchivo();
    }

    @Override
    public List<ListaPersonalizada> listarTodas() throws PersistenciaException {
        return new ArrayList<>(items);
    }

    @Override
    public void guardarTodo(List<ListaPersonalizada> listas) throws PersistenciaException {
        this.items = listas;
        escribirEnArchivo();
    }
}
