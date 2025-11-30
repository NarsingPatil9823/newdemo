package org.example.login;
import org.example.login.validation.LoginValidator;
import org.junit.Test;
public class LoginValidatorTest {

    LoginValidator validator = new LoginValidator();

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyUsername() {
        validator.validate("", "password123");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyPassword() {
        validator.validate("admin", "");
    }

    @Test
    public void testValidInputs() {
        validator.validate("patil", "patil123");
    }
}