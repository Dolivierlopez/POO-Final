package com.animeorganizer.ui;

import com.animeorganizer.model.Anime;
import com.animeorganizer.model.Genero;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;

@SuppressWarnings("serial")
public class AnimeTableModel extends AbstractTableModel {

    private final String[] columnNames = {"Título", "Año", "Estudio", "Capítulos", "Estado", "Calificación", "Géneros"};
    private List<Anime> animeList;

    public AnimeTableModel(List<Anime> animeList) {
        this.animeList = animeList;
    }

    @Override
    public int getRowCount() {
        return animeList.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Anime anime = animeList.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return anime.getTitulo();
            case 1:
                return anime.getAnioLanzamiento();
            case 2:
                return anime.getEstudio();
            case 3:
                return anime.getCantidadCapitulos();
            case 4:
                return anime.getEstado().getDisplayName();
            case 5:
                return anime.getCalificacion();
            case 6:
                return formatGeneros(anime.getGeneros());
            default:
                return null;
        }
    }

    private String formatGeneros(Set<Genero> generos) {
        if (generos == null || generos.isEmpty()) {
            return "";
        }
        return generos.stream()
                .map(Enum::name)
                .collect(Collectors.joining(", "));
    }

    public void setAnimeList(List<Anime> animeList) {
        this.animeList = animeList;
        fireTableDataChanged();
    }

    public Anime getAnimeAt(int rowIndex) {
        return animeList.get(rowIndex);
    }
}
