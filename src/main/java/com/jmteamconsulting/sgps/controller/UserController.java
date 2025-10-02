package com.jmteamconsulting.sgps.controller;

import com.jmteamconsulting.sgps.models.User;
import com.jmteamconsulting.sgps.persistence.UserPersistenceController;
import java.util.List;

public class UserController {
    UserPersistenceController persistenceController = new UserPersistenceController();
    
    public void createUser(User u) {
        persistenceController.createUser(u);
    }
    
    public List<User> getUsers() {
        return persistenceController.getUsers();
    }
}
