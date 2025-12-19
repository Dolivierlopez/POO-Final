package com.animeorganizer.ui;

import com.animeorganizer.model.Anime;
import com.animeorganizer.model.Estado;
import com.animeorganizer.model.Genero;
import java.awt.*;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import javax.swing.*;

@SuppressWarnings("serial")
public class AnimeFormDialog extends JDialog {

    private JTextField tituloField, anioField, estudioField, capitulosField;
    private JComboBox<Estado> estadoComboBox;
    private JComboBox<Integer> calificacionComboBox;
    private JList<Genero> generosList;

    private Anime anime;
    private boolean confirmed;

    public AnimeFormDialog(Frame owner, String title, Anime animeToEdit) {
        super(owner, title, true);
        this.anime = animeToEdit;
        this.confirmed = false;

        initComponents();
        if (animeToEdit != null) {
            populateFields(animeToEdit);
        }

        pack();
        setLocationRelativeTo(owner);
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Título:"), gbc);
        gbc.gridx = 1;
        tituloField = new JTextField(20);
        formPanel.add(tituloField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        formPanel.add(new JLabel("Año:"), gbc);
        gbc.gridx = 1;
        anioField = new JTextField(5);
        formPanel.add(anioField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        formPanel.add(new JLabel("Estudio:"), gbc);
        gbc.gridx = 1;
        estudioField = new JTextField(20);
        formPanel.add(estudioField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        formPanel.add(new JLabel("Capítulos:"), gbc);
        gbc.gridx = 1;
        capitulosField = new JTextField(5);
        formPanel.add(capitulosField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        formPanel.add(new JLabel("Estado:"), gbc);
        gbc.gridx = 1;
        estadoComboBox = new JComboBox<>(Estado.values());
        formPanel.add(estadoComboBox, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        formPanel.add(new JLabel("Calificación:"), gbc);
        gbc.gridx = 1;
        calificacionComboBox = new JComboBox<>(new Integer[]{1, 2, 3, 4, 5});
        formPanel.add(calificacionComboBox, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        gbc.anchor = GridBagConstraints.NORTH;
        formPanel.add(new JLabel("Géneros:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        generosList = new JList<>(Genero.values());
        generosList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        formPanel.add(new JScrollPane(generosList), gbc);

        add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton okButton = new JButton("Aceptar");
        okButton.addActionListener(e -> onConfirm());
        buttonPanel.add(okButton);

        JButton cancelButton = new JButton("Cancelar");
        cancelButton.addActionListener(e -> onCancel());
        buttonPanel.add(cancelButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void populateFields(Anime anime) {
        tituloField.setText(anime.getTitulo());
        anioField.setText(String.valueOf(anime.getAnioLanzamiento()));
        estudioField.setText(anime.getEstudio());
        capitulosField.setText(String.valueOf(anime.getCantidadCapitulos()));
        estadoComboBox.setSelectedItem(anime.getEstado());
        calificacionComboBox.setSelectedItem(anime.getCalificacion());

        int[] selectedIndices = anime.getGeneros().stream()
                .mapToInt(g -> Arrays.asList(Genero.values()).indexOf(g))
                .filter(i -> i >= 0)
                .toArray();
        generosList.setSelectedIndices(selectedIndices);

        if (this.anime != null) {
            tituloField.setEditable(false); 
        }
    }

    private void onConfirm() {
        try {
            String titulo = tituloField.getText();
            int anio = Integer.parseInt(anioField.getText());
            String estudio = estudioField.getText();
            int capitulos = Integer.parseInt(capitulosField.getText());
            Estado estado = (Estado) estadoComboBox.getSelectedItem();
            int calificacion = (int) calificacionComboBox.getSelectedItem();
            Set<Genero> generos = new HashSet<>(generosList.getSelectedValuesList());

            if (this.anime == null) {
                this.anime = new Anime(titulo, anio, estudio, capitulos, estado, calificacion, generos);
            } else {
                this.anime.setAnioLanzamiento(anio);
                this.anime.setEstudio(estudio);
                this.anime.setCantidadCapitulos(capitulos);
                this.anime.setEstado(estado);
                this.anime.setCalificacion(calificacion);
                this.anime.setGeneros(generos);
            }
            confirmed = true;
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Año y capítulos deben ser números.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de Validación", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onCancel() {
        confirmed = false;
        dispose();
    }

    public Anime getAnime() {
        return anime;
    }

    public boolean isConfirmed() {
        return confirmed;
    }
}
