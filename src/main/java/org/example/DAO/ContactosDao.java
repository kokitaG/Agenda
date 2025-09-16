package org.example.DAO;

import org.example.model.Contactos;
import java.util.List;


public interface ContactosDao {

    /**
     * Crea un nuevo contacto en la base de datos.
     * @param c El objeto Contactos a crear.
     * @return El objeto Contactos con el ID y la fecha de creación asignados por la base de datos.
     */
    Contactos crear(Contactos c);

    /**
     * Lista todos los contactos de la base de datos.
     * @return Una lista de objetos Contactos.
     */
    List<Contactos> listarTodos();

    // Aquí puedes añadir más métodos según tus necesidades, por ejemplo:
    // void editar(Contactos c);
    // void borrar(UUID id);
    // Contactos buscarPorId(UUID id);
}