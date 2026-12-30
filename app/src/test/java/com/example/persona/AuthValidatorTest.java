package com.example.persona;

import com.example.persona.database.AuthManager;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class AuthValidatorTest {

    @Test
    public void validEmail_returnsTrue() {
        assertTrue(AuthManager.isValidEmail("historian@persona.app"));
        assertTrue(AuthManager.isValidEmail("  user.name+1@example.co.uk  "));
    }

    @Test
    public void invalidEmail_returnsFalse() {
        assertFalse(AuthManager.isValidEmail(null));
        assertFalse(AuthManager.isValidEmail(""));
        assertFalse(AuthManager.isValidEmail("   "));
        assertFalse(AuthManager.isValidEmail("not-an-email"));
        assertFalse(AuthManager.isValidEmail("user@domain"));
        assertFalse(AuthManager.isValidEmail("@example.com"));
    }

    @Test
    public void validPassword_returnsTrue() {
        assertTrue(AuthManager.isValidPassword("Persona123"));
        assertTrue(AuthManager.isValidPassword("123456"));
    }

    @Test
    public void invalidPassword_returnsFalse() {
        assertFalse(AuthManager.isValidPassword(null));
        assertFalse(AuthManager.isValidPassword(""));
        assertFalse(AuthManager.isValidPassword("12345"));
    }
}
