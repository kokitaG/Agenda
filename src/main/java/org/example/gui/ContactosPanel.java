package org.example.gui;

import javax.swing.*;
import javax.swing.table.TableRowSorter;
import javax.swing.RowFilter;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.UUID;

import org.example.model.Contactos;
import org.example.model.Categoria;

public class ContactosPanel extends JPanel {

    private final JTable tablaContactos;
    private final ContactosTableModel tableModel;
    private final TableRowSorter<ContactosTableModel> sorter;
    private List<Contactos> contactosDeEjemplo;

    public ContactosPanel() {
        setLayout(new BorderLayout());

        crearDatosDeEjemplo();

        tableModel = new ContactosTableModel(contactosDeEjemplo);
        tablaContactos = new JTable(tableModel);

        sorter = new TableRowSorter<>(tableModel);
        tablaContactos.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(tablaContactos);
        add(scrollPane, BorderLayout.CENTER);

        List<Categoria> categorias = List.of(
                new Categoria("Todos"),
                new Categoria("Cliente"),
                new Categoria("Proveedor"),
                new Categoria("Familia"),
                new Categoria("Amigos")
        );

        JComboBox<Categoria> comboCategorias = new JComboBox<>(categorias.toArray(new Categoria[0]));

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Filtrar por categoría:"));
        topPanel.add(comboCategorias);
        add(topPanel, BorderLayout.NORTH);

        JPanel btnPanel = new JPanel();
        JButton btnCrear = new JButton("Crear");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        btnPanel.add(btnCrear);
        btnPanel.add(btnEditar);
        btnPanel.add(btnEliminar);
        add(btnPanel, BorderLayout.SOUTH);

        btnCrear.addActionListener(e -> abrirFormularioDeCreacion());
        btnEditar.addActionListener(e -> abrirFormularioDeEdicion());
        btnEliminar.addActionListener(e -> eliminarContactoSeleccionado());

        comboCategorias.addActionListener(e -> filtrarContactos(comboCategorias.getSelectedItem()));
    }

    private void crearDatosDeEjemplo() {
        Categoria clientes = new Categoria("Cliente");
        Categoria proveedores = new Categoria("Proveedor");
        Categoria familia = new Categoria("Familia");
        Categoria amigos = new Categoria("Amigos");

        contactosDeEjemplo = new ArrayList<>(List.of(
                new Contactos("Juan Pérez", "555-1234", List.of(clientes, proveedores)),
                new Contactos("Ana García", "555-5678", List.of(familia, amigos)),
                new Contactos("Carlos Ruíz", "555-9012", List.of(clientes)),
                new Contactos("María López", "555-3456", List.of(amigos)),
                new Contactos("Pedro González", "555-7890", List.of(proveedores, familia))
        ));
    }

    private void abrirFormularioDeCreacion() {
        ContactosFormDialog dialog = new ContactosFormDialog((JFrame) SwingUtilities.getWindowAncestor(this));
        dialog.setVisible(true);
        actualizarTabla();
    }

    private void abrirFormularioDeEdicion() {
        int filaSeleccionada = tablaContactos.getSelectedRow();
        if (filaSeleccionada >= 0) {
            Contactos contactoSeleccionado = tableModel.getContactoAt(filaSeleccionada);
            ContactosFormDialog dialog = new ContactosFormDialog((JFrame) SwingUtilities.getWindowAncestor(this));
            dialog.setContactoParaEditar(contactoSeleccionado);
            dialog.setVisible(true);
            actualizarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un contacto para editar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void eliminarContactoSeleccionado() {
        int filaSeleccionada = tablaContactos.getSelectedRow();
        if (filaSeleccionada >= 0) {
            int confirmacion = JOptionPane.showConfirmDialog(this, "¿Estás seguro de que deseas eliminar este contacto?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
            if (confirmacion == JOptionPane.YES_OPTION) {
                contactosDeEjemplo.remove(filaSeleccionada);
                actualizarTabla();
                JOptionPane.showMessageDialog(this, "Contacto eliminado con éxito.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un contacto para eliminar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void filtrarContactos(Object categoriaSeleccionada) {
        if (categoriaSeleccionada.toString().equals("Todos")) {
            sorter.setRowFilter(null);
        } else {
            RowFilter<ContactosTableModel, Object> rowFilter = new RowFilter<ContactosTableModel, Object>() {
                @Override
                public boolean include(Entry<? extends ContactosTableModel, ? extends Object> entry) {
                    ContactosTableModel model = entry.getModel();
                    Integer rowIndex = (Integer) entry.getIdentifier();
                    Contactos contacto = model.getContactoAt(rowIndex);

                    return contacto.getCategorias().stream()
                            .anyMatch(c -> c.getNombre().equals(categoriaSeleccionada.toString()));
                }
            };
            sorter.setRowFilter(rowFilter);
        }
    }

    public void actualizarTabla() {
        tableModel.fireTableDataChanged();
    }
}