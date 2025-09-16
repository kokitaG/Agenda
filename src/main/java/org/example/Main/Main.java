package org.example.Main;

import org.example.DAO.jdbc.ContactosDaoJdbc;
import org.example.db.Database;
import org.example.gui.Aplicacion;
import org.example.model.Contactos;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;


public class Main {
    public static void main(String[] args) {

        // Cierra la conexión a la base de datos cuando la aplicación se cierra
        // Runtime.getRuntime().addShutdownHook(new Thread(() -> {
        //     Database.closeConnection();
        // }));
        var dao = new ContactosDaoJdbc();

// Crear uno
        Contactos nuevo = new Contactos("Maria Ramirez", "50212345678");
        nuevo = dao.crear(nuevo);
        System.out.println("Creado: " + nuevo);

        // Intenta establecer el "look and feel" del sistema
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Inicia la interfaz gráfica en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> {
            // Comenta la línea que intentaría obtener la conexión para evitar el error
            // Connection conn = Database.getConnection();

            Aplicacion app = new Aplicacion();
            app.setVisible(true);
        });
    }
}