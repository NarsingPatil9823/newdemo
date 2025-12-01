package org.example.login.repository;


//DATA LAYER — Repository
import org.example.login.model.User;
import java.util.HashMap;
import java.util.Map;

public class UserRepository {

    private final Map<String, User> userDB = new HashMap<>();

//    public UserRepository() {
//        Corporate-level credentials (can replace with DB)
//        userDB.put("narsing", new User("narsing", "narsing123"));
//        userDB.put("patil", new User("patil", "patil123"));
//    }

    public User findUser(String username) {
        return userDB.get(username);
    }
}

