package com.example.persona;

import com.example.persona.database.AuthManager;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class AuthValidatorTest {

    @Test
    public void validName_returnsTrue() {
        assertTrue(AuthManager.isValidName("Ada Lovelace"));
        assertTrue(AuthManager.isValidName("  Al  "));
    }

    @Test
    public void invalidName_returnsFalse() {
        assertFalse(AuthManager.isValidName(null));
        assertFalse(AuthManager.isValidName(""));
        assertFalse(AuthManager.isValidName("   "));
        assertFalse(AuthManager.isValidName("A"));
    }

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

    @Test
    public void passwordsMatch_worksCorrectly() {
        assertTrue(AuthManager.doPasswordsMatch("Persona123", "Persona123"));
        assertFalse(AuthManager.doPasswordsMatch("Persona123", "persona123"));
        assertFalse(AuthManager.doPasswordsMatch("Persona123", ""));
        assertFalse(AuthManager.doPasswordsMatch(null, "Persona123"));
        assertFalse(AuthManager.doPasswordsMatch("Persona123", null));
    }

    @Test
    public void resetCodeValidation_worksCorrectly() {
        assertTrue(AuthManager.isValidResetCode("123456"));
        assertTrue(AuthManager.isValidResetCode(" 004921 "));
        assertFalse(AuthManager.isValidResetCode(null));
        assertFalse(AuthManager.isValidResetCode(""));
        assertFalse(AuthManager.isValidResetCode("12345"));
        assertFalse(AuthManager.isValidResetCode("1234567"));
        assertFalse(AuthManager.isValidResetCode("12ab56"));
    }
}
