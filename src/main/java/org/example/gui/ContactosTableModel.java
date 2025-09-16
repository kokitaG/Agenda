package org.example.gui;

import org.example.model.Contactos;
import org.example.model.Categoria;
import javax.swing.table.AbstractTableModel;
import java.util.List;
import java.util.stream.Collectors;

public class ContactosTableModel extends AbstractTableModel {

    private List<Contactos> contactos;
    private final String[] columnNames = {"ID", "Nombre", "Teléfono", "Categorías"};

    public ContactosTableModel(List<Contactos> contactos) {
        this.contactos = contactos;
    }

    public void setContactos(List<Contactos> contactos) {
        this.contactos = contactos;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return contactos.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Contactos contacto = contactos.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> contacto.getId();
            case 1 -> contacto.getNombre();
            case 2 -> contacto.getTelefono();
            case 3 -> contacto.getCategorias().stream()
                    .map(Categoria::getNombre)
                    .collect(Collectors.joining(", "));
            default -> null;
        };
    }

    // Nuevo método para obtener un objeto Contactos de una fila seleccionada
    public Contactos getContactoAt(int rowIndex) {
        return contactos.get(rowIndex);
    }
}