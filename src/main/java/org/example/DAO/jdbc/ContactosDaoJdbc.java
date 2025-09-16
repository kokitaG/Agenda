package org.example.DAO.jdbc;

import org.example.db.Database;
import org.example.DAO.ContactosDao;
import org.example.model.Contactos;
import org.example.model.Categoria; // Importa la clase Categoria

import java.sql.*;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ContactosDaoJdbc implements ContactosDao {

    @Override
    public Contactos crear(Contactos c) {
        String sql = "INSERT INTO contactos (nombre, telefono) VALUES (?, ?) RETURNING id, created_at";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getNombre());
            ps.setString(2, c.getTelefono());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    UUID id = rs.getObject("id", UUID.class);
                    OffsetDateTime createdAt = rs.getObject("created_at", OffsetDateTime.class);

                    // Crea un nuevo objeto con los datos de la base de datos
                    return new Contactos(id, c.getNombre(), c.getTelefono(), c.getCategorias(), createdAt);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Contactos> listarTodos() {
        String sql = "SELECT id, nombre, telefono, created_at FROM contactos";
        List<Contactos> contactos = new ArrayList<>();

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Contactos contacto = new Contactos(
                        rs.getObject("id", UUID.class),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        new ArrayList<Categoria>(), // Asume una lista vacía de categorías por ahora
                        rs.getObject("created_at", OffsetDateTime.class)
                );
                contactos.add(contacto);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return contactos;
    }
}