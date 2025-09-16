package org.example.gui;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;

public class CategoriasPanel extends JPanel {

    public CategoriasPanel() {
        setLayout(new BorderLayout());
        JLabel titleLabel = new JLabel("Gestión de Categorías", SwingConstants.CENTER);
        add(titleLabel, BorderLayout.CENTER);
    }
}