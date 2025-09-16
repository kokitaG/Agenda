package org.example.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainPanel extends JPanel {

    private final JPanel cards;
    private final ContactosPanel contactosPanel;
    private final CategoriasPanel categoriasPanel;
    private final static String CONTACTOS_PANEL = "Contactos";
    private final static String CATEGORIAS_PANEL = "Categorias";

    public MainPanel() {
        setLayout(new BorderLayout());

        // Paneles que se mostrarán en la tarjeta
        contactosPanel = new ContactosPanel();
        categoriasPanel = new CategoriasPanel();

        // Configura el CardLayout
        cards = new JPanel(new CardLayout());
        cards.add(contactosPanel, CONTACTOS_PANEL);
        cards.add(categoriasPanel, CATEGORIAS_PANEL);

        // Barra de navegación
        JPanel navPanel = new JPanel();
        JButton btnContactos = new JButton("Contactos");
        JButton btnCategorias = new JButton("Categorías");

        navPanel.add(btnContactos);
        navPanel.add(btnCategorias);

        // Agrega listeners para cambiar de vista
        btnContactos.addActionListener(e -> {
            CardLayout cl = (CardLayout) (cards.getLayout());
            cl.show(cards, CONTACTOS_PANEL);
        });

        btnCategorias.addActionListener(e -> {
            CardLayout cl = (CardLayout) (cards.getLayout());
            cl.show(cards, CATEGORIAS_PANEL);
        });

        add(navPanel, BorderLayout.NORTH);
        add(cards, BorderLayout.CENTER);
    }
}