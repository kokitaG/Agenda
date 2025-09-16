package org.example.gui;

import org.example.model.Contactos;
import javax.swing.*;
import java.awt.*;

public class ContactosFormDialog extends JDialog {
    private final JTextField txtNombre;
    private final JTextField txtTelefono;
    private final JButton btnGuardar;
    private final JButton btnCancelar;
    private Contactos contacto;

    public ContactosFormDialog(JFrame parent) {
        super(parent, "Formulario de Contacto", true); // Título y modal
        setSize(400, 250);
        setLocationRelativeTo(parent);

        // Inicializar componentes
        txtNombre = new JTextField(20);
        txtTelefono = new JTextField(20);
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");

        // Paneles y Layout
        JPanel formPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        formPanel.add(new JLabel("Nombre:"));
        formPanel.add(txtNombre);
        formPanel.add(new JLabel("Teléfono:"));
        formPanel.add(txtTelefono);

        JPanel btnPanel = new JPanel();
        btnPanel.add(btnGuardar);
        btnPanel.add(btnCancelar);

        add(formPanel, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        // Agregar listeners
        btnGuardar.addActionListener(e -> {
            guardarContacto();
            dispose(); // Cierra el diálogo después de guardar
        });

        btnCancelar.addActionListener(e -> dispose()); // Cierra el diálogo
    }

    // Método para rellenar el formulario en caso de edición
    public void setContactoParaEditar(Contactos contacto) {
        this.contacto = contacto;
        txtNombre.setText(contacto.getNombre());
        txtTelefono.setText(contacto.getTelefono());
        setTitle("Editar Contacto");
    }

    // Método para obtener los datos del formulario
    private void guardarContacto() {
        String nombre = txtNombre.getText();
        String telefono = txtTelefono.getText();

        if (nombre.isEmpty() || telefono.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre y Teléfono son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (this.contacto == null) {
            // Lógica para crear un nuevo contacto
            JOptionPane.showMessageDialog(this, "Contacto CREADO: " + nombre);
            // TODO: Añadir a la lista de contactos
        } else {
            // Lógica para editar un contacto existente
            this.contacto.setNombre(nombre);
            this.contacto.setTelefono(telefono);
            JOptionPane.showMessageDialog(this, "Contacto EDITADO: " + nombre);
            // TODO: Actualizar el contacto en la lista
        }
    }
}