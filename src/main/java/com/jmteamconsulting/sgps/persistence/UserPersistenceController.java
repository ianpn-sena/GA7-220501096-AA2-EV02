package com.jmteamconsulting.sgps.persistence;

import com.jmteamconsulting.sgps.models.User;
import java.util.List;

/**
 * Controlador de persistencia para el modelo User.
 * 
 * @author ianpineda
 */
public class UserPersistenceController {
    // Crea un controlador JPA para el modelo User.
    UserJpaController userJpaController = new UserJpaController();
    
    /**
     * Inserta un registro User en la base de datos.
     * 
     * @param u El User a insertar
     */
    public void createUser(User u) {
        userJpaController.create(u);
    }

    /**
     * Obtiene un listado de todos los User de la base de datos.
     * 
     * @return Listado de instancias User que representan registros de la base de datos
     */
    public List<User> getUsers() {
        return userJpaController.findUserEntities();
    }
}
