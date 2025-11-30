package org.example.login;

import org.example.login.service.AuthService;
import org.junit.Test;



import static org.junit.Assert.*;

public class AuthServiceTest {

    AuthService auth = new AuthService();



    @Test
    public void testSuccessLogin() {
        assertTrue(auth.login("patil", "patil123"));
    }

    @Test
    public void testFailedLogin() {
        assertFalse(auth.login("admin", "wrongpass"));
    }
}