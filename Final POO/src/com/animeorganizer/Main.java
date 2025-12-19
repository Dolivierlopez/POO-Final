package com.animeorganizer;

import com.animeorganizer.exception.PersistenciaException;
import com.animeorganizer.model.Anime;
import com.animeorganizer.repository.AnimeRepositoryImpl;
import com.animeorganizer.repository.IAnimeRepository;
import com.animeorganizer.service.AnimeServiceImpl;
import com.animeorganizer.service.IAnimeService;
import com.animeorganizer.ui.MainFrame;
import com.animeorganizer.util.SampleDataGenerator;
import java.util.List;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        IAnimeRepository animeRepository = new AnimeRepositoryImpl("anime_catalog.dat");
        com.animeorganizer.repository.IListaRepository listaRepository = new com.animeorganizer.repository.ListaRepositoryImpl("listas_catalog.dat");

        IAnimeService animeService = new AnimeServiceImpl(animeRepository);
        com.animeorganizer.service.IListaService listaService = new com.animeorganizer.service.ListaServiceImpl(listaRepository, animeRepository);

        try {
            if (animeService.getCatalogo().isEmpty()) {
                System.out.println("Catálogo vacío. Generando datos de ejemplo...");
                List<Anime> sampleAnimes = SampleDataGenerator.createSampleAnimeList();
                for (Anime anime : sampleAnimes) {
                    try {
                        animeService.agregarAnime(anime);
                    } catch (Exception e) {
                    }
                }
                System.out.println("Datos de ejemplo guardados.");
            }
        } catch (PersistenciaException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "No se pudo cargar o guardar el catálogo inicial.", "Error Crítico de Persistencia", JOptionPane.ERROR_MESSAGE);
        }
        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame(animeService, listaService);
            mainFrame.setVisible(true);
        });
    }
}