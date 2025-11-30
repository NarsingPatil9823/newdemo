package org.example.login.validation;


//3. VALIDATION LAYER
public class LoginValidator {

    public void validate(String username, String password) {

        if (username == null || username.trim().isEmpty())
            throw new IllegalArgumentException("Username cannot be empty");

        if (password == null || password.trim().isEmpty())
            throw new IllegalArgumentException("Password cannot be empty");

        if (username.length() < 4)
            throw new IllegalArgumentException("Username must be at least 4 characters");

        if (password.length() < 6)
            throw new IllegalArgumentException("Password must be at least 6 characters");
    }
}
