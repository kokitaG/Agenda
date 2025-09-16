package org.example.DAO;

public interface UsuarioDao {
    boolean autenticar(String usuario, String contrasena);
}