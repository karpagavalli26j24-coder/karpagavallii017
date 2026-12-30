package com.example.persona.activities;

import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.persona.R;
import com.example.persona.database.AuthManager;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.security.SecureRandom;
import java.util.Locale;

public class ForgotPasswordActivity extends AppCompatActivity {

    public static final String EXTRA_PREFILL_EMAIL = "prefill_email";

    private View rootView;
    private View cardStepEmail;
    private View cardStepReset;
    private TextView tvCodeBanner;

    private TextInputLayout tilEmail;
    private TextInputEditText etEmail;

    private TextInputLayout tilResetCode;
    private TextInputLayout tilNewPassword;
    private TextInputLayout tilConfirmNewPassword;
    private TextInputEditText etResetCode;
    private TextInputEditText etNewPassword;
    private TextInputEditText etConfirmNewPassword;

    private AuthManager authManager;
    private final SecureRandom secureRandom = new SecureRandom();
    private String verifiedEmail = "";
    private String activeResetCode = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_forgot_password);

        authManager = new AuthManager(this);

        rootView = findViewById(R.id.forgot_root);
        ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bindViews();
        prefillEmailIfProvided();
        attachListeners();
    }

    private void bindViews() {
        cardStepEmail = findViewById(R.id.card_step_email);
        cardStepReset = findViewById(R.id.card_step_reset);
        tvCodeBanner = findViewById(R.id.tv_code_banner);

        tilEmail = findViewById(R.id.til_forgot_email);
        etEmail = findViewById(R.id.et_forgot_email);

        tilResetCode = findViewById(R.id.til_reset_code);
        tilNewPassword = findViewById(R.id.til_new_password);
        tilConfirmNewPassword = findViewById(R.id.til_confirm_new_password);
        etResetCode = findViewById(R.id.et_reset_code);
        etNewPassword = findViewById(R.id.et_new_password);
        etConfirmNewPassword = findViewById(R.id.et_confirm_new_password);
    }

    private void prefillEmailIfProvided() {
        String prefill = getIntent().getStringExtra(EXTRA_PREFILL_EMAIL);
        if (prefill != null && !prefill.trim().isEmpty()) {
            etEmail.setText(prefill.trim());
        }
    }

    private void attachListeners() {
        etEmail.addTextChangedListener(clearErrorOnEdit(tilEmail));
        etResetCode.addTextChangedListener(clearErrorOnEdit(tilResetCode));
        etNewPassword.addTextChangedListener(clearErrorOnEdit(tilNewPassword));
        etConfirmNewPassword.addTextChangedListener(clearErrorOnEdit(tilConfirmNewPassword));

        etEmail.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                requestRecoveryCode();
                return true;
            }
            return false;
        });

        etConfirmNewPassword.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                attemptPasswordReset();
                return true;
            }
            return false;
        });

        findViewById(R.id.btn_send_code).setOnClickListener(v -> requestRecoveryCode());
        findViewById(R.id.btn_reset_password).setOnClickListener(v -> attemptPasswordReset());
        findViewById(R.id.btn_resend_code).setOnClickListener(v -> resendCode());
        findViewById(R.id.btn_back_to_login).setOnClickListener(v -> finishWithTransition());
    }

    private void requestRecoveryCode() {
        hideKeyboard();

        String email = getText(etEmail).trim();
        if (email.isEmpty()) {
            tilEmail.setError(getString(R.string.error_email_required));
            return;
        }
        if (!AuthManager.isValidEmail(email)) {
            tilEmail.setError(getString(R.string.error_email_invalid));
            return;
        }
        if (!authManager.accountExists(email)) {
            tilEmail.setError(getString(R.string.error_account_not_found));
            return;
        }

        tilEmail.setError(null);
        verifiedEmail = email;
        activeResetCode = generateResetCode();

        tvCodeBanner.setText(getString(R.string.msg_code_sent_banner, verifiedEmail, activeResetCode));
        cardStepEmail.setVisibility(View.GONE);
        cardStepReset.setVisibility(View.VISIBLE);
        cardStepReset.startAnimation(AnimationUtils.loadAnimation(this, R.anim.fade_in));
    }

    private void resendCode() {
        activeResetCode = generateResetCode();
        tvCodeBanner.setText(getString(R.string.msg_code_sent_banner, verifiedEmail, activeResetCode));
        Snackbar.make(
                rootView,
                getString(R.string.msg_code_resent, activeResetCode),
                Snackbar.LENGTH_LONG
        ).show();
    }

    private void attemptPasswordReset() {
        hideKeyboard();

        String code = getText(etResetCode).trim();
        String newPassword = getText(etNewPassword);
        String confirmPassword = getText(etConfirmNewPassword);

        boolean valid = true;

        if (code.isEmpty()) {
            tilResetCode.setError(getString(R.string.error_reset_code_required));
            valid = false;
        } else if (!AuthManager.isValidResetCode(code) || !code.equals(activeResetCode)) {
            tilResetCode.setError(getString(R.string.error_reset_code_invalid));
            valid = false;
        } else {
            tilResetCode.setError(null);
        }

        if (newPassword.isEmpty()) {
            tilNewPassword.setError(getString(R.string.error_password_required));
            valid = false;
        } else if (!AuthManager.isValidPassword(newPassword)) {
            tilNewPassword.setError(getString(R.string.error_password_short));
            valid = false;
        } else {
            tilNewPassword.setError(null);
        }

        if (confirmPassword.isEmpty()) {
            tilConfirmNewPassword.setError(getString(R.string.error_confirm_password_required));
            valid = false;
        } else if (!AuthManager.doPasswordsMatch(newPassword, confirmPassword)) {
            tilConfirmNewPassword.setError(getString(R.string.error_passwords_mismatch));
            valid = false;
        } else {
            tilConfirmNewPassword.setError(null);
        }

        if (!valid) {
            return;
        }

        if (authManager.resetPassword(verifiedEmail, newPassword)) {
            new MaterialAlertDialogBuilder(this)
                    .setTitle(R.string.title_password_reset_done)
                    .setMessage(R.string.msg_password_reset_success)
                    .setCancelable(false)
                    .setPositiveButton(R.string.action_sign_in, (dialog, which) -> finishWithTransition())
                    .show();
        } else {
            Snackbar.make(rootView, R.string.error_account_not_found, Snackbar.LENGTH_SHORT).show();
        }
    }

    private String generateResetCode() {
        return String.format(Locale.US, "%06d", secureRandom.nextInt(1_000_000));
    }

    private void finishWithTransition() {
        finish();
        applyCloseTransition();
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
    private void applyCloseTransition() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            overrideActivityTransition(
                    OVERRIDE_TRANSITION_CLOSE,
                    R.anim.fade_in,
                    R.anim.fade_out
            );
        } else {
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        }
    }
}
