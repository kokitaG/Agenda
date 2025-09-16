package org.example.gui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.*;

public class LoginPanel extends JPanel {

    private final JTextField txtUsuario;
    private final JPasswordField txtContrasena;
    private final JButton btnLogin;
    private final Aplicacion parentFrame;

    // Usuario y contraseña quemados (hardcoded) para pruebas
    private static final String USUARIO_QUEMADO = "admin";
    private static final String CONTRASENA_QUEMADA = "1234";

    public LoginPanel(Aplicacion parentFrame) {
        this.parentFrame = parentFrame;

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Componentes del formulario
        JLabel lblUsuario = new JLabel("Usuario:");
        txtUsuario = new JTextField(15);
        JLabel lblContrasena = new JLabel("Contraseña:");
        txtContrasena = new JPasswordField(15);
        btnLogin = new JButton("Iniciar Sesión");

        // Agrega los componentes al panel
        gbc.gridx = 0; gbc.gridy = 0;
        add(lblUsuario, gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        add(txtUsuario, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        add(lblContrasena, gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        add(txtContrasena, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        add(btnLogin, gbc);

        // Agrega un listener para el botón
        btnLogin.addActionListener(e -> verificarLogin());
    }

    private void verificarLogin() {
        String usuario = txtUsuario.getText();
        String contrasena = new String(txtContrasena.getPassword());

        // Lógica de autenticación con la contraseña quemada
        if (usuario.equals(USUARIO_QUEMADO) && contrasena.equals(CONTRASENA_QUEMADA)) {
            JOptionPane.showMessageDialog(this, "¡Inicio de sesión exitoso!");
            parentFrame.showMainPanel();
        } else {
            JOptionPane.showMessageDialog(this, "Credenciales incorrectas.", "Error de Login", JOptionPane.ERROR_MESSAGE);
        }
    }
}