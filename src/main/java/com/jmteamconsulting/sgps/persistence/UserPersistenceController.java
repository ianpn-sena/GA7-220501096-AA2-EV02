package com.jmteamconsulting.sgps.persistence;

import com.jmteamconsulting.sgps.models.User;
import java.util.List;

public class UserPersistenceController {
    UserJpaController userJpaController = new UserJpaController();
    
    public void createUser(User u) {
        userJpaController.create(u);
    }
    
    public List<User> getUsers() {
        return userJpaController.findUserEntities();
    }
}
