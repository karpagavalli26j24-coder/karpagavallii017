package com.example.persona.activities;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.persona.R;
import com.example.persona.database.AuthManager;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class RegisterActivity extends AppCompatActivity {

    private TextInputLayout tilName;
    private TextInputLayout tilEmail;
    private TextInputLayout tilPassword;
    private TextInputLayout tilConfirmPassword;
    private TextInputEditText etName;
    private TextInputEditText etEmail;
    private TextInputEditText etPassword;
    private TextInputEditText etConfirmPassword;
    private AuthManager authManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        authManager = new AuthManager(this);

        View rootView = findViewById(R.id.register_root);
        ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bindViews();
        attachListeners();
    }

    private void bindViews() {
        tilName = findViewById(R.id.til_name);
        tilEmail = findViewById(R.id.til_reg_email);
        tilPassword = findViewById(R.id.til_reg_password);
        tilConfirmPassword = findViewById(R.id.til_confirm_password);
        etName = findViewById(R.id.et_name);
        etEmail = findViewById(R.id.et_reg_email);
        etPassword = findViewById(R.id.et_reg_password);
        etConfirmPassword = findViewById(R.id.et_confirm_password);
    }

    private void attachListeners() {
        etName.addTextChangedListener(clearErrorOnEdit(tilName));
        etEmail.addTextChangedListener(clearErrorOnEdit(tilEmail));
        etPassword.addTextChangedListener(clearErrorOnEdit(tilPassword));
        etConfirmPassword.addTextChangedListener(clearErrorOnEdit(tilConfirmPassword));

        etConfirmPassword.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                attemptRegistration();
                return true;
            }
            return false;
        });

        findViewById(R.id.btn_register).setOnClickListener(v -> attemptRegistration());
        findViewById(R.id.btn_go_to_login).setOnClickListener(v -> {
            finish();
            applySmoothTransition(false);
        });
    }

    private void attemptRegistration() {
        hideKeyboard();

        String name = getText(etName).trim();
        String email = getText(etEmail).trim();
        String password = getText(etPassword);
        String confirmPassword = getText(etConfirmPassword);

        boolean valid = true;

        if (name.isEmpty()) {
            tilName.setError(getString(R.string.error_name_required));
            valid = false;
        } else if (!AuthManager.isValidName(name)) {
            tilName.setError(getString(R.string.error_name_short));
            valid = false;
        } else {
            tilName.setError(null);
        }

        if (email.isEmpty()) {
            tilEmail.setError(getString(R.string.error_email_required));
            valid = false;
        } else if (!AuthManager.isValidEmail(email)) {
            tilEmail.setError(getString(R.string.error_email_invalid));
            valid = false;
        } else if (authManager.accountExists(email)) {
            tilEmail.setError(getString(R.string.error_email_exists));
            valid = false;
        } else {
            tilEmail.setError(null);
        }

        if (password.isEmpty()) {
            tilPassword.setError(getString(R.string.error_password_required));
            valid = false;
        } else if (!AuthManager.isValidPassword(password)) {
            tilPassword.setError(getString(R.string.error_password_short));
            valid = false;
        } else {
            tilPassword.setError(null);
        }

        if (confirmPassword.isEmpty()) {
            tilConfirmPassword.setError(getString(R.string.error_confirm_password_required));
            valid = false;
        } else if (!AuthManager.doPasswordsMatch(password, confirmPassword)) {
            tilConfirmPassword.setError(getString(R.string.error_passwords_mismatch));
            valid = false;
        } else {
            tilConfirmPassword.setError(null);
        }

        if (!valid) {
            return;
        }

        if (authManager.registerUser(name, email, password)) {
            authManager.createSession(email, true);
            Toast.makeText(
                    this,
                    getString(R.string.msg_register_success, name),
                    Toast.LENGTH_SHORT
            ).show();
            navigateToMain(email, name);
        } else {
            tilEmail.setError(getString(R.string.error_email_exists));
        }
    }

    private void navigateToMain(String email, String name) {
        Intent intent = new Intent(RegisterActivity.this, MainActivity.class);
        intent.putExtra("user_email", email);
        intent.putExtra("user_name", name);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        applySmoothTransition(true);
    }

    private void hideKeyboard() {
        View currentFocus = getCurrentFocus();
        if (currentFocus != null) {
            InputMethodManager imm = getSystemService(InputMethodManager.class);
            if (imm != null) {
                imm.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        }
    }

    private static String getText(TextInputEditText editText) {
        Editable text = editText.getText();
        return text == null ? "" : text.toString();
    }

    private static TextWatcher clearErrorOnEdit(TextInputLayout layout) {
        return new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                layout.setError(null);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };
    }

    @SuppressWarnings("deprecation")
    private void applySmoothTransition(boolean isOpen) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            overrideActivityTransition(
                    isOpen ? OVERRIDE_TRANSITION_OPEN : OVERRIDE_TRANSITION_CLOSE,
                    R.anim.fade_in,
                    R.anim.fade_out
            );
        } else {
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        }
    }
}
