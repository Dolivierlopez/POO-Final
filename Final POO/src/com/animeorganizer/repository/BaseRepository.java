package com.animeorganizer.repository;

import com.animeorganizer.exception.PersistenciaException;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseRepository<T extends Serializable> {

    protected final String filePath;
    protected List<T> items;

    public BaseRepository(String filePath) {
        this.filePath = filePath;
        this.items = cargarDesdeArchivo();
    }

    @SuppressWarnings("unchecked")
    private List<T> cargarDesdeArchivo() {
        File file = new File(filePath);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<T>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Advertencia: No se pudo cargar el archivo " + filePath + ". Se iniciará con una lista vacía. Error: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    protected void escribirEnArchivo() throws PersistenciaException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(items);
        } catch (IOException e) {
            throw new PersistenciaException("Error al escribir en el archivo: " + filePath, e);
        }
    }
}
