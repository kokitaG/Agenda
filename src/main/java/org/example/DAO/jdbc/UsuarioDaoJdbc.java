package org.example.DAO.jdbc;

import org.example.db.Database;
import org.example.DAO.UsuarioDao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDaoJdbc implements UsuarioDao {

    @Override
    public boolean autenticar(String usuario, String contrasena) {
        String sql = "SELECT contrasena_hash FROM users WHERE username = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String contrasenaHash = rs.getString("contrasena_hash");
                    // TODO: Aquí debes comparar la contrasena (texto plano) con el hash de la base de datos
                    // Utiliza una librería como BCrypt para hacer esto de forma segura
                    // Por ahora, para pruebas, puedes comparar el texto plano (NO RECOMENDADO)
                    return contrasena.equals(contrasenaHash);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
