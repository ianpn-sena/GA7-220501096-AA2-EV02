package com.jmteamconsulting.sgps.controller;

import com.jmteamconsulting.sgps.models.User;
import com.jmteamconsulting.sgps.persistence.UserPersistenceController;
import java.util.List;

/**
 * Controlador para el modelo User usado por UserServlet.
 * 
 * @author ianpineda
 */
public class UserController {
    // Crea un controlador de persistencia.
    UserPersistenceController persistenceController = new UserPersistenceController();
    
    /**
     * Inserta un registro User en la base de datos.
     * 
     * @param u El User a insertar
     */
    public void createUser(User u) {
        persistenceController.createUser(u);
    }
    
    /**
     * Obtiene un listado de todos los User de la base de datos.
     * 
     * @return Listado de instancias User que representan registros de la base de datos
     */
    public List<User> getUsers() {
        return persistenceController.getUsers();
    }
}
