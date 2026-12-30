package com.example.persona.database;

import android.content.Context;
import android.content.SharedPreferences;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Local offline authentication, registration, and session store backed by SharedPreferences.
 */
public class AuthManager {

    private static final String PREFS_NAME = "persona_auth_prefs";
    private static final String KEY_LOGGED_IN = "is_logged_in";
    private static final String KEY_REMEMBER_ME = "remember_me";
    private static final String KEY_USER_EMAIL = "current_user_email";
    private static final String KEY_USER_NAME = "current_user_name";
    private static final String KEY_PASSWORD_PREFIX = "pw_hash_";
    private static final String KEY_NAME_PREFIX = "user_name_";

    // Pre-seeded local demo account for offline testing (stored hashed with salt).
    public static final String DEMO_NAME = "Archive Historian";
    public static final String DEMO_EMAIL = "historian@persona.app";
    public static final String DEMO_PASSWORD_PLAIN_HINT = "Persona123";
    private static final String SALT = "persona_archive_v1_";
    private static final int MIN_NAME_LENGTH = 2;
    private static final int MIN_PASSWORD_LENGTH = 6;
    private static final int RESET_CODE_LENGTH = 6;

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );

    private final SharedPreferences prefs;

    public AuthManager(Context context) {
        this.prefs = context.getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        ensureDemoAccountSeeded();
    }

    private void ensureDemoAccountSeeded() {
        String key = passwordKey(DEMO_EMAIL);
        if (!prefs.contains(key)) {
            prefs.edit()
                    .putString(key, hashPassword(DEMO_EMAIL, DEMO_PASSWORD_PLAIN_HINT))
                    .putString(nameKey(DEMO_EMAIL), DEMO_NAME)
                    .apply();
        } else if (!prefs.contains(nameKey(DEMO_EMAIL))) {
            prefs.edit().putString(nameKey(DEMO_EMAIL), DEMO_NAME).apply();
        }
    }

    public static boolean isValidName(String name) {
        return name != null && name.trim().length() >= MIN_NAME_LENGTH;
    }

    public static boolean isValidEmail(String email) {
        if (email == null) {
            return false;
        }
        String trimmed = email.trim();
        return !trimmed.isEmpty() && EMAIL_PATTERN.matcher(trimmed).matches();
    }

    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= MIN_PASSWORD_LENGTH;
    }

    public static boolean doPasswordsMatch(String password, String confirmPassword) {
        return password != null && confirmPassword != null && password.equals(confirmPassword);
    }

    public static boolean isValidResetCode(String code) {
        if (code == null) {
            return false;
        }
        String trimmed = code.trim();
        if (trimmed.length() != RESET_CODE_LENGTH) {
            return false;
        }
        for (int i = 0; i < trimmed.length(); i++) {
            if (!Character.isDigit(trimmed.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public boolean resetPassword(String email, String newPassword) {
        if (!isValidEmail(email) || !isValidPassword(newPassword)) {
            return false;
        }
        String normalized = normalizeEmail(email);
        if (!prefs.contains(passwordKey(normalized))) {
            return false;
        }
        prefs.edit()
                .putString(passwordKey(normalized), hashPassword(normalized, newPassword))
                .apply();
        return true;
    }

    public boolean accountExists(String email) {
        if (!isValidEmail(email)) {
            return false;
        }
        return prefs.contains(passwordKey(normalizeEmail(email)));
    }

    public boolean registerUser(String name, String email, String password) {
        if (!isValidName(name) || !isValidEmail(email) || !isValidPassword(password)) {
            return false;
        }
        String normalized = normalizeEmail(email);
        if (prefs.contains(passwordKey(normalized))) {
            return false;
        }
        prefs.edit()
                .putString(passwordKey(normalized), hashPassword(normalized, password))
                .putString(nameKey(normalized), name.trim())
                .apply();
        return true;
    }

    public boolean authenticate(String email, String password) {
        if (!isValidEmail(email) || !isValidPassword(password)) {
            return false;
        }
        String normalized = normalizeEmail(email);
        String storedHash = prefs.getString(passwordKey(normalized), null);
        if (storedHash == null) {
            return false;
        }
        String candidateHash = hashPassword(normalized, password);
        return MessageDigest.isEqual(
                storedHash.getBytes(StandardCharsets.UTF_8),
                candidateHash.getBytes(StandardCharsets.UTF_8)
        );
    }

    public void createSession(String email, boolean rememberMe) {
        String normalized = normalizeEmail(email);
        String displayName = prefs.getString(nameKey(normalized), "");
        prefs.edit()
                .putBoolean(KEY_LOGGED_IN, rememberMe)
                .putBoolean(KEY_REMEMBER_ME, rememberMe)
                .putString(KEY_USER_EMAIL, normalized)
                .putString(KEY_USER_NAME, displayName)
                .apply();
    }

    public boolean isLoggedIn() {
        return prefs.getBoolean(KEY_LOGGED_IN, false)
                && prefs.getBoolean(KEY_REMEMBER_ME, false);
    }

    public String getCurrentUserEmail() {
        return prefs.getString(KEY_USER_EMAIL, "");
    }

    public String getCurrentUserName() {
        return prefs.getString(KEY_USER_NAME, "");
    }

    public void logout() {
        prefs.edit()
                .putBoolean(KEY_LOGGED_IN, false)
                .putBoolean(KEY_REMEMBER_ME, false)
                .remove(KEY_USER_EMAIL)
                .remove(KEY_USER_NAME)
                .apply();
    }

    static String hashPassword(String normalizedEmail, String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            String input = SALT + normalizedEmail + ":" + password;
            byte[] hashed = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder(hashed.length * 2);
            for (byte b : hashed) {
                hex.append(String.format(Locale.US, "%02x", b));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 algorithm unavailable", e);
        }
    }

    private static String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.US);
    }

    private static String passwordKey(String normalizedEmail) {
        return KEY_PASSWORD_PREFIX + normalizedEmail;
    }

    private static String nameKey(String normalizedEmail) {
        return KEY_NAME_PREFIX + normalizedEmail;
    }
}
