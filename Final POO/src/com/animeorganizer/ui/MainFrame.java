package com.animeorganizer.ui;

import com.animeorganizer.exception.PersistenciaException;
import com.animeorganizer.exception.ValidacionException;
import com.animeorganizer.model.Anime;
import com.animeorganizer.model.Estado;
import com.animeorganizer.model.Genero;
import com.animeorganizer.service.IAnimeService;
import com.animeorganizer.service.IListaService;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

@SuppressWarnings("serial")
public class MainFrame extends JFrame {

    private final IAnimeService animeService;
    private final IListaService listaService;
    private JTable animeTable;
    private AnimeTableModel tableModel;

    private JTextField searchField;
    private JComboBox<Genero> generoFilterComboBox;
    private JComboBox<Estado> estadoFilterComboBox;
    private JComboBox<String> calificacionFilterComboBox;
    private JTextField anioDesdeField;
    private JTextField anioHastaField;
    private JButton editButton;
    private JButton deleteButton;

    private static final Color BG_COLOR = new Color(240, 240, 240);
    private static final Color HEADER_COLOR = new Color(220, 220, 220);
    private static final Color ACCENT_COLOR = new Color(70, 130, 180);

    public MainFrame(IAnimeService animeService, IListaService listaService) {
        this.animeService = animeService;
        this.listaService = listaService;
        setTitle("Organizador de Animé");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        loadAnimeListSafe();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));

        JToolBar toolBar = createToolBar();
        add(toolBar, BorderLayout.NORTH);

        JPanel filterPanel = createFilterPanel();
        add(filterPanel, BorderLayout.EAST);

        JPanel tablePanel = createTablePanel();
        add(tablePanel, BorderLayout.CENTER);

        animeTable.getSelectionModel().addListSelectionListener(e -> updateButtonState());
        updateButtonState(); 
    }

    private JToolBar createToolBar() {
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);
        toolBar.setBorder(new EmptyBorder(5, 5, 5, 5));
        toolBar.setBackground(HEADER_COLOR);

        addButtonToToolBar(toolBar, "➕ Agregar", "Agregar un nuevo animé", this::agregarAnime);
        editButton = addButtonToToolBar(toolBar, "✏️ Modificar", "Modificar el animé seleccionado", this::modificarAnime);
        deleteButton = addButtonToToolBar(toolBar, "❌ Eliminar", "Eliminar el animé seleccionado", this::eliminarAnime);

        toolBar.addSeparator(new Dimension(20, 0));

        addButtonToToolBar(toolBar, "📊 Estadísticas", "Ver estadísticas del catálogo", this::mostrarEstadisticas);
        addButtonToToolBar(toolBar, "📚 Listas", "Gestionar listas personalizadas", this::gestionarListas);

        return toolBar;
    }

    private JButton addButtonToToolBar(JToolBar toolBar, String text, String tooltip, Runnable action) {
        JButton button = new JButton(text);
        button.setToolTipText(tooltip);
        button.setFocusPainted(false);
        button.addActionListener(e -> action.run());
        toolBar.add(button);
        return button;
    }

    private JPanel createFilterPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Filtros y Búsqueda"));
        panel.setBackground(BG_COLOR);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;

        panel.add(new JLabel("Buscar por Título:"), gbc);
        gbc.gridy++;
        searchField = new JTextField(15);
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                buscarPorTitulo();
            }
        });
        panel.add(searchField, gbc);

        gbc.gridy++;
        panel.add(new JLabel("Género:"), gbc);
        gbc.gridy++;
        generoFilterComboBox = new JComboBox<>(Genero.values());
        generoFilterComboBox.insertItemAt(null, 0);
        generoFilterComboBox.setSelectedIndex(0);
        panel.add(generoFilterComboBox, gbc);

        gbc.gridy++;
        panel.add(new JLabel("Estado:"), gbc);
        gbc.gridy++;
        estadoFilterComboBox = new JComboBox<>(Estado.values());
        estadoFilterComboBox.insertItemAt(null, 0);
        estadoFilterComboBox.setSelectedIndex(0);
        panel.add(estadoFilterComboBox, gbc);

        gbc.gridy++;
        panel.add(new JLabel("Calificación Mínima:"), gbc);
        gbc.gridy++;
        calificacionFilterComboBox = new JComboBox<>(new String[]{"Todas", "1", "2", "3", "4", "5"});
        panel.add(calificacionFilterComboBox, gbc);

        gbc.gridy++;
        panel.add(new JLabel("Rango de Años:"), gbc);
        gbc.gridy++;
        JPanel aniosPanel = new JPanel(new GridLayout(1, 2, 5, 0));
        anioDesdeField = new JTextField();
        anioHastaField = new JTextField();
        aniosPanel.add(anioDesdeField);
        aniosPanel.add(new JLabel(" - "));
        aniosPanel.add(anioHastaField);
        panel.add(aniosPanel, gbc);

        gbc.gridy++;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel filterButtonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton applyFiltersButton = new JButton("Aplicar");
        applyFiltersButton.addActionListener(e -> aplicarFiltros());
        filterButtonsPanel.add(applyFiltersButton);
        JButton clearFiltersButton = new JButton("Limpiar");
        clearFiltersButton.addActionListener(e -> limpiarFiltros());
        filterButtonsPanel.add(clearFiltersButton);
        panel.add(filterButtonsPanel, gbc);

        gbc.gridy++;
        gbc.weighty = 1.0;
        panel.add(new JLabel(), gbc);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(0, 10, 10, 10));
        panel.setBackground(BG_COLOR);

        tableModel = new AnimeTableModel(List.of());
        animeTable = new JTable(tableModel);
        animeTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        animeTable.setFillsViewportHeight(true);
        animeTable.getTableHeader().setBackground(HEADER_COLOR);
        animeTable.getTableHeader().setForeground(Color.BLACK);
        
        animeTable.setAutoCreateRowSorter(true);

        JScrollPane scrollPane = new JScrollPane(animeTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }
    
    private void updateButtonState() {
        boolean selected = animeTable.getSelectedRow() != -1;
        editButton.setEnabled(selected);
        deleteButton.setEnabled(selected);
    }

    private void loadAnimeListSafe() {
        try {
            List<Anime> animes = animeService.getCatalogo();
            tableModel.setAnimeList(animes);
            animeTable.setRowHeight(26);
            animeTable.setAutoCreateRowSorter(true);
        } catch (PersistenciaException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar el catálogo: " + e.getMessage(), "Error de Persistencia", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void agregarAnime() {
        AnimeFormDialog dialog = new AnimeFormDialog(this, "Agregar Nuevo Animé", null);
        dialog.setVisible(true);

        if (dialog.isConfirmed()) {
            Anime newAnime = dialog.getAnime();
            try {
                animeService.agregarAnime(newAnime);
                loadAnimeListSafe();
            } catch (ValidacionException | PersistenciaException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void modificarAnime() {
        int selectedRow = animeTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione un animé para modificar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Anime animeToEdit = tableModel.getAnimeAt(selectedRow);
        AnimeFormDialog dialog = new AnimeFormDialog(this, "Modificar Animé", new Anime(animeToEdit.getTitulo(), animeToEdit.getAnioLanzamiento(), animeToEdit.getEstudio(), animeToEdit.getCantidadCapitulos(), animeToEdit.getEstado(), animeToEdit.getCalificacion(), animeToEdit.getGeneros()));
        dialog.setVisible(true);

        if (dialog.isConfirmed()) {
            Anime updatedAnime = dialog.getAnime();
            try {
                animeService.modificarAnime(updatedAnime);
                loadAnimeListSafe();
            } catch (ValidacionException | PersistenciaException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void eliminarAnime() {
        int selectedRow = animeTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione un animé para eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Anime animeToDelete = tableModel.getAnimeAt(selectedRow);
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de que desea eliminar '" + animeToDelete.getTitulo() + "'?",
                "Confirmar Eliminación",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                animeService.eliminarAnime(animeToDelete.getTitulo());
                loadAnimeListSafe();
            } catch (PersistenciaException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de Persistencia", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void buscarPorTitulo() {
        try {
            String query = searchField.getText();
            List<Anime> result = animeService.buscarPorTitulo(query);
            tableModel.setAnimeList(result);
        } catch (PersistenciaException e) {
             JOptionPane.showMessageDialog(this, "Error al buscar: " + e.getMessage(), "Error de Persistencia", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void aplicarFiltros() {
        try {
            Genero genero = (Genero) generoFilterComboBox.getSelectedItem();
            Estado estado = (Estado) estadoFilterComboBox.getSelectedItem();
            int calificacionMinima = calificacionFilterComboBox.getSelectedIndex();

            Integer anioDesde = parseInteger(anioDesdeField.getText());
            Integer anioHasta = parseInteger(anioHastaField.getText());

            List<Anime> result = animeService.filtrar(genero, estado, calificacionMinima, anioDesde, anioHasta);
            tableModel.setAnimeList(result);
        } catch (PersistenciaException e) {
            JOptionPane.showMessageDialog(this, "Error al filtrar: " + e.getMessage(), "Error de Persistencia", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private Integer parseInteger(String text) {
        if (text == null || text.trim().isEmpty()) {
            return null;
        }
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private void limpiarFiltros() {
        searchField.setText("");
        generoFilterComboBox.setSelectedIndex(0);
        estadoFilterComboBox.setSelectedIndex(0);
        calificacionFilterComboBox.setSelectedIndex(0);
        anioDesdeField.setText("");
        anioHastaField.setText("");
        loadAnimeListSafe();
    }
    
    private void ordenarPor(Comparator<Anime> comparator) {
        try {
            List<Anime> sortedList = animeService.ordenar(comparator);
            tableModel.setAnimeList(sortedList);
        } catch (PersistenciaException e) {
             JOptionPane.showMessageDialog(this, "Error al ordenar: " + e.getMessage(), "Error de Persistencia", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarEstadisticas() {
        try {
            double promedioGlobal = animeService.getPromedioCalificacionesGlobal();
            String top3Global = animeService.getTopNCalificados(3).stream()
                    .map(a -> String.format("  - %s (%d)", a.getTitulo(), a.getCalificacion()))
                    .collect(Collectors.joining("\n"));

            StringBuilder sb = new StringBuilder();
            sb.append("Estadísticas del Catálogo\n\n");
            sb.append(String.format("Promedio de Calificaciones Global: %.2f\n\n", promedioGlobal));
            sb.append("Top 3 Animé Mejor Calificados:\n").append(top3Global).append("\n\n");
            sb.append("Cantidad de Animé por Estado:\n");

            animeService.getCantidadAnimePorEstado().forEach((estado, count) ->
                    sb.append(String.format("  - %s: %d\n", estado.getDisplayName(), count))
            );
            
            sb.append("\nTop 3 Géneros más Frecuentes:\n");
            animeService.getTop3GenerosMasFrecuentes().forEach(g -> sb.append("  - ").append(g.name()).append("\n"));


            JOptionPane.showMessageDialog(this, sb.toString(), "Estadísticas", JOptionPane.INFORMATION_MESSAGE);
        } catch (PersistenciaException e) {
             JOptionPane.showMessageDialog(this, "Error al calcular estadísticas: " + e.getMessage(), "Error de Persistencia", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void gestionarListas() {
        try {
            ListaManagerDialog dlg = new ListaManagerDialog(this, listaService, animeService);
            dlg.setVisible(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error abriendo gestor de listas: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
