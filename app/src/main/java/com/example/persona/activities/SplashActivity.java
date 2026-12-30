package com.example.persona.activities;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.persona.R;
import com.example.persona.database.AuthManager;

public class SplashActivity extends AppCompatActivity {

    private static final long SPLASH_DELAY_MS = 2000L;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable navigateRunnable = this::navigateToWelcome;
    private boolean hasNavigated = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(
                this,
                SystemBarStyle.dark(Color.TRANSPARENT),
                SystemBarStyle.dark(Color.TRANSPARENT)
        );
        setContentView(R.layout.activity_splash);

        View rootView = findViewById(R.id.splash_root);
        ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        startSplashAnimations();
        handler.postDelayed(navigateRunnable, SPLASH_DELAY_MS);
    }

    private void startSplashAnimations() {
        Animation logoAnim = AnimationUtils.loadAnimation(this, R.anim.splash_logo_in);
        Animation textAnim = AnimationUtils.loadAnimation(this, R.anim.splash_text_in);

        findViewById(R.id.splash_logo).startAnimation(logoAnim);
        findViewById(R.id.splash_app_name).startAnimation(textAnim);
        findViewById(R.id.splash_divider).startAnimation(textAnim);
        findViewById(R.id.splash_tagline).startAnimation(textAnim);
        findViewById(R.id.splash_footer).startAnimation(textAnim);
    }

    private void navigateToWelcome() {
        if (hasNavigated || isFinishing()) {
            return;
        }
        hasNavigated = true;

        AuthManager authManager = new AuthManager(this);
        Class<?> nextScreen = authManager.isLoggedIn()
                ? MainActivity.class
                : WelcomeActivity.class;
        Intent intent = new Intent(SplashActivity.this, nextScreen);
        startActivity(intent);
        applySmoothTransition();
        finish();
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

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(navigateRunnable);
        super.onDestroy();
    }
}
