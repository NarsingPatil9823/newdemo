package org.example.login.service;

import org.example.login.model.User;
import org.example.login.repository.UserRepository;
import org.example.login.validation.LoginValidator;

import java.util.HashMap;
import java.util.Map;

public class AuthService {

    private final UserRepository userRepository = new UserRepository();
    private final LoginValidator loginValidator = new LoginValidator();
    private final Map<String, User> userDB1 = new HashMap<>();

    // Constructor to initialize local user database
    public AuthService() {
        // add default users
        userDB1.put("narsing", new User("narsing", "narsing123"));
        userDB1.put("patil", new User("patil", "patil123"));
    }

    // Checks if username/password is valid
    public boolean login(String username, String password) {
        loginValidator.validate(username, password);

        // First check admin
        if ("admin".equals(username) && "admin123".equals(password)) {
            return true;
        }

        // Then check normal users
        User user = userDB1.get(username);
        return user != null && user.getPassword().equals(password);
    }

    // Returns role: "admin" or "user", null if invalid
    public String getRole(String username, String password) {
        if ("admin".equals(username) && "admin123".equals(password)) {
            return "admin";
        }

        User user = userDB1.get(username);
        if (user != null && user.getPassword().equals(password)) {
            return "user";
        }

        return null; // invalid login
    }
}
