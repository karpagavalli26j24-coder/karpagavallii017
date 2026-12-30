package com.example.persona.activities;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.persona.R;
import com.example.persona.database.AuthManager;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {

    private View rootView;
    private TextInputLayout tilEmail;
    private TextInputLayout tilPassword;
    private TextInputEditText etEmail;
    private TextInputEditText etPassword;
    private MaterialCheckBox cbRememberMe;
    private AuthManager authManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        authManager = new AuthManager(this);

        rootView = findViewById(R.id.login_root);
        ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bindViews();
        attachListeners();
    }

    private void bindViews() {
        tilEmail = findViewById(R.id.til_email);
        tilPassword = findViewById(R.id.til_password);
        etEmail = findViewById(R.id.et_email);
        etPassword = findViewById(R.id.et_password);
        cbRememberMe = findViewById(R.id.cb_remember_me);
    }

    private void attachListeners() {
        etEmail.addTextChangedListener(clearErrorOnEdit(tilEmail));
        etPassword.addTextChangedListener(clearErrorOnEdit(tilPassword));

        etPassword.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                attemptLogin();
                return true;
            }
            return false;
        });

        findViewById(R.id.btn_sign_in).setOnClickListener(v -> attemptLogin());
        findViewById(R.id.btn_forgot_password).setOnClickListener(v -> showForgotPasswordDialog());
        findViewById(R.id.btn_fill_demo).setOnClickListener(v -> fillDemoCredentials());
        findViewById(R.id.btn_go_to_register).setOnClickListener(v -> openRegisterScreen());
    }

    private void openRegisterScreen() {
        startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
        applySmoothTransition();
    }

    private void fillDemoCredentials() {
        etEmail.setText(AuthManager.DEMO_EMAIL);
        etPassword.setText(AuthManager.DEMO_PASSWORD_PLAIN_HINT);
        tilEmail.setError(null);
        tilPassword.setError(null);
    }

    private void attemptLogin() {
        hideKeyboard();

        String email = getText(etEmail).trim();
        String password = getText(etPassword);

        boolean valid = true;

        if (email.isEmpty()) {
            tilEmail.setError(getString(R.string.error_email_required));
            valid = false;
        } else if (!AuthManager.isValidEmail(email)) {
            tilEmail.setError(getString(R.string.error_email_invalid));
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

        if (!valid) {
            return;
        }

        if (authManager.authenticate(email, password)) {
            authManager.createSession(email, cbRememberMe.isChecked());
            navigateToMain(email);
        } else {
            tilPassword.setError(getString(R.string.error_invalid_credentials));
            Snackbar.make(rootView, R.string.error_invalid_credentials, Snackbar.LENGTH_SHORT).show();
        }
    }

    private void navigateToMain(String email) {
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        intent.putExtra("user_email", email);
        startActivity(intent);
        applySmoothTransition();
        finish();
    }

    private void showForgotPasswordDialog() {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.forgot_password_title)
                .setMessage(R.string.forgot_password_message)
                .setPositiveButton(R.string.action_ok, null)
                .show();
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
    private void applySmoothTransition() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            overrideActivityTransition(
                    OVERRIDE_TRANSITION_OPEN,
                    R.anim.fade_in,
                    R.anim.fade_out
            );
        } else {
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        }
    }
}
