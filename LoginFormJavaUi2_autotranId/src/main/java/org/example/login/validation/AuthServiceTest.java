package org.example.login.validation;

import org.example.login.service.AuthService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.*;

class AuthServiceTest {

    private AuthService authService;

    @BeforeEach
    void setUp() {
        authService = new AuthService();
    }

    // ---------- VALID CASE ----------
    @Test
    void testLoginValidCredentials() {
        assertTrue(authService.login("narsing", "narsing123"));
    }


    // ---------- INVALID PASSWORD ----------
    @Test
    void testLoginValidUserInvalidPassword() {
        assertFalse(authService.login("admin", "wrongpass"));
    }

    @Test
    void testLoginValidUserEmptyPassword() {
        assertFalse(authService.login("admin", ""));
    }

    @Test
    void testLoginValidUserSpacesOnlyPassword() {
        assertFalse(authService.login("admin", "       "));
    }

    @Test
    void testLoginValidUserSpecialCharsPassword() {
        assertFalse(authService.login("admin", "@#$%"));
    }

    @Test
    void testLoginValidUserSqlInjection() {
        assertFalse(authService.login("admin", "' OR '1'='1"));
    }






    // ---------- INVALID USERNAME ----------
    @Test
    void testLoginInvalidUsernameValidPassword() {
        assertFalse(authService.login("wronguser", "admin123"));
    }

    @Test
    void testLoginEmptyUsernameValidPassword() {
        assertFalse(authService.login("", "admin123"));
    }

    @Test
    void testLoginSpacesOnlyUsername() {
        assertFalse(authService.login("   ", "admin123"));
    }

    @Test
    void testLoginSqlInjectionUsername() {
        assertFalse(authService.login("' OR ''='", "admin123"));
    }

    @Test
    void testLoginSpecialCharsUsername() {
        assertFalse(authService.login("@#$%", "admin123"));
    }





    // ---------- BOTH INVALID --------------------------------------------------------------------------------------
    @Test
    void testLoginInvalidUsernameAndPassword() {
        assertFalse(authService.login("wronguser", "wrongpass"));
    }

    @Test
    void testLoginEmptyUsernameAndPassword() {
        assertFalse(authService.login("", ""));
    }

    @Test
    void testLoginSpacesUsernameAndPassword() {
        assertFalse(authService.login("   ", "   "));
    }

    @Test
    void testLoginSqlInjectionBoth() {
        assertFalse(authService.login("' OR '1'='1", "' OR '1'='1"));
    }

    @Test
    void testLoginSpecialCharsBoth() {
        assertFalse(authService.login("@#$%", "!@#$%"));
    }

    // ---------- USERNAME EDGE CASES ----------
    @Test
    void testUsernameTooShort() {
        assertFalse(authService.login("narsing", "admin123"));
    }

    @Test
    void testUsernameTooLong() {
        String longUser = "a".repeat(51);
        assertFalse(authService.login(longUser, "admin123"));
    }

    @Test
    void testUsernameWithEmoji() {
        assertFalse(authService.login("user😀", "admin123"));
    }

    @Test
    void testUsernameWithUnsafeChars() {
        assertFalse(authService.login("user<>/?{}", "admin123"));
    }

    @Test
    void testUsernameCaseSensitivity() {
        assertFalse(authService.login("Admin", "admin123")); // Assuming case-sensitive
    }

    // ---------- PASSWORD EDGE CASES -----------------------------------------------------------------------------
    @Test
    void testPasswordTooShort() {
        assertFalse(authService.login("admin", "123"));
    }

    @Test
    void testPasswordTooLong() {
        String longPass = "a".repeat(101);
        assertFalse(authService.login("admin", longPass));
    }

    @Test
    void testPasswordAllSpaces() {
        assertFalse(authService.login("admin", "    "));
    }

    @Test
    void testPasswordWithEmoji() {
        assertFalse(authService.login("admin", "pass😀"));
    }

    @Test
    void testPasswordOnlyNumbers() {
        assertFalse(authService.login("admin", "123456")); // If policy requires letters
    }

    @Test
    void testPasswordOnlyLetters() {
        assertFalse(authService.login("admin", "password")); // If policy requires numbers
    }

    // ---------- SECURITY ----------
    @Test
    void testSqlInjectionAttempt() {
        assertFalse(authService.login("' OR 1=1 --", "' OR 1=1 --"));
    }

    @Test
    void testXSSAttempt() {
        assertFalse(authService.login("<script>alert(1)</script>", "password"));
    }

    @Test
    void testVeryLongInput() {
        String veryLong = "a".repeat(10000);
        assertFalse(authService.login(veryLong, veryLong));
    }
}
