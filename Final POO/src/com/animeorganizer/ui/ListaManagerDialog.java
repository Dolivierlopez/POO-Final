package com.animeorganizer.ui;

import com.animeorganizer.exception.PersistenciaException;
import com.animeorganizer.model.Anime;
import com.animeorganizer.model.ListaPersonalizada;
import com.animeorganizer.service.IAnimeService;
import com.animeorganizer.service.IListaService;
import java.awt.*;
import java.util.List;
import javax.swing.*;

@SuppressWarnings("serial")
public class ListaManagerDialog extends JDialog {

    private final IListaService listaService;
    private final IAnimeService animeService;

    private JList<ListaPersonalizada> listasJList;

    public ListaManagerDialog(Frame owner, IListaService listaService, IAnimeService animeService) throws PersistenciaException {
        super(owner, "Gestor de Listas", true);
        this.listaService = listaService;
        this.animeService = animeService;

        initComponents();
        setSize(600, 400);
        setLocationRelativeTo(owner);
    }

    private void initComponents() throws PersistenciaException {
        setLayout(new BorderLayout());

        listasJList = new JList<>();
        refreshListModel();

        add(new JScrollPane(listasJList), BorderLayout.CENTER);

        JPanel right = new JPanel();
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));

        JButton createBtn = new JButton("Crear Lista");
        createBtn.addActionListener(e -> crearLista());
        right.add(createBtn);

        JButton deleteBtn = new JButton("Eliminar Lista");
        deleteBtn.addActionListener(e -> eliminarLista());
        right.add(deleteBtn);

        JButton agregarAnimeBtn = new JButton("Agregar Anime Seleccionado");
        agregarAnimeBtn.addActionListener(e -> agregarAnimeALista());
        right.add(agregarAnimeBtn);

        JButton quitarAnimeBtn = new JButton("Quitar Anime de la Lista");
        quitarAnimeBtn.addActionListener(e -> quitarAnimeDeListaDialog());
        right.add(quitarAnimeBtn);

        JButton verContenidoBtn = new JButton("Ver Contenido");
        verContenidoBtn.addActionListener(e -> verContenido());
        right.add(verContenidoBtn);

        add(right, BorderLayout.EAST);
    }

    private void refreshListModel() throws PersistenciaException {
        List<ListaPersonalizada> listas = listaService.listarListas();
        DefaultListModel<ListaPersonalizada> model = new DefaultListModel<>();
        for (ListaPersonalizada l : listas) model.addElement(l);
        listasJList.setModel(model);
    }

    private void crearLista() {
        String nombre = JOptionPane.showInputDialog(this, "Nombre de la nueva lista:");
        if (nombre == null || nombre.trim().isEmpty()) return;
        try {
            listaService.crearLista(nombre.trim());
            refreshListModel();
        } catch (PersistenciaException e) {
            JOptionPane.showMessageDialog(this, "Error creando lista: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarLista() {
        ListaPersonalizada sel = listasJList.getSelectedValue();
        if (sel == null) return;
        int r = JOptionPane.showConfirmDialog(this, "Eliminar lista '" + sel.getNombre() + "'?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) {
            try {
                listaService.eliminarLista(sel.getNombre());
                refreshListModel();
            } catch (PersistenciaException e) {
                JOptionPane.showMessageDialog(this, "Error eliminando lista: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void agregarAnimeALista() {
        ListaPersonalizada sel = listasJList.getSelectedValue();
        if (sel == null) { JOptionPane.showMessageDialog(this, "Seleccione una lista primero."); return; }
        try {
            List<Anime> catalogo = animeService.getCatalogo();
            if (catalogo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El catálogo está vacío.");
                return;
            }
            DefaultListModel<Anime> model = new DefaultListModel<>();
            for (Anime a : catalogo) model.addElement(a);
            JList<Anime> listaAnimadas = new JList<>(model);
            listaAnimadas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            int option = JOptionPane.showConfirmDialog(this, new JScrollPane(listaAnimadas), "Seleccionar animé para agregar", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (option == JOptionPane.OK_OPTION) {
                Anime seleccionado = listaAnimadas.getSelectedValue();
                if (seleccionado != null) {
                    listaService.agregarAnimeALista(sel.getNombre(), seleccionado.getTitulo());
                    JOptionPane.showMessageDialog(this, "Animé agregado a la lista si no estaba presente.");
                    refreshListModel();
                }
            }
        } catch (PersistenciaException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void quitarAnimeDeListaDialog() {
        ListaPersonalizada sel = listasJList.getSelectedValue();
        if (sel == null) { JOptionPane.showMessageDialog(this, "Seleccione una lista primero."); return; }
        List<Anime> animes = sel.getAnimes();
        if (animes.isEmpty()) {
            JOptionPane.showMessageDialog(this, "La lista está vacía.");
            return;
        }
        DefaultListModel<Anime> model = new DefaultListModel<>();
        for (Anime a : animes) model.addElement(a);
        JList<Anime> listaAnimados = new JList<>(model);
        listaAnimados.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        int option = JOptionPane.showConfirmDialog(this, new JScrollPane(listaAnimados), "Seleccionar animé para quitar", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (option == JOptionPane.OK_OPTION) {
            Anime seleccionado = listaAnimados.getSelectedValue();
            if (seleccionado != null) {
                try {
                    listaService.quitarAnimeDeLista(sel.getNombre(), seleccionado.getTitulo());
                    JOptionPane.showMessageDialog(this, "Animé quitado de la lista.");
                    refreshListModel();
                } catch (PersistenciaException e) {
                    JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    private void verContenido() {
        ListaPersonalizada sel = listasJList.getSelectedValue();
        if (sel == null) return;
        StringBuilder sb = new StringBuilder();
        for (Anime a : sel.getAnimes()) sb.append(a.getTitulo()).append(" (" ).append(a.getCalificacion()).append(")\n");
        JOptionPane.showMessageDialog(this, sb.length() == 0 ? "Lista vacía" : sb.toString(), "Contenido - " + sel.getNombre(), JOptionPane.INFORMATION_MESSAGE);
    }
}
