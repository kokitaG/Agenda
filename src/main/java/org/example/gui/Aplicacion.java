package org.example.gui;

import javax.swing.*;
import java.awt.*;

public class Aplicacion extends JFrame {

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel mainPanel = new JPanel(cardLayout);

    public Aplicacion() {
        super("Gestor de Contactos");

        // Establece el tamaño para la ventana de login
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        // Crea las vistas
        LoginPanel loginPanel = new LoginPanel(this);
        MainPanel mainContentPanel = new MainPanel();

        mainPanel.add(loginPanel, "Login");
        mainPanel.add(mainContentPanel, "Main");

        add(mainPanel);

        // Muestra la vista de Login al inicio
        cardLayout.show(mainPanel, "Login");
    }

    public void showMainPanel() {
        cardLayout.show(mainPanel, "Main");
        setTitle("Gestor de Contactos");

        // Ajusta el tamaño de la ventana para la vista principal
        setSize(800, 600);
        setLocationRelativeTo(null);
    }
}