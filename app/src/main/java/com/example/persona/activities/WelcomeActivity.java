package com.example.persona.activities;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.persona.R;

public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_welcome);

        View rootView = findViewById(R.id.welcome_root);
        ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        startEntryAnimations();
        findViewById(R.id.btn_get_started).setOnClickListener(v -> openLoginScreen());
    }

    private void startEntryAnimations() {
        Animation logoAnim = AnimationUtils.loadAnimation(this, R.anim.splash_logo_in);
        Animation contentAnim = AnimationUtils.loadAnimation(this, R.anim.splash_text_in);

        findViewById(R.id.welcome_logo).startAnimation(logoAnim);
        findViewById(R.id.welcome_title).startAnimation(contentAnim);
        findViewById(R.id.welcome_subtitle).startAnimation(contentAnim);
        findViewById(R.id.welcome_chips).startAnimation(contentAnim);
        findViewById(R.id.welcome_card).startAnimation(contentAnim);
        findViewById(R.id.welcome_footer).startAnimation(contentAnim);
        findViewById(R.id.btn_get_started).startAnimation(contentAnim);
    }

    @SuppressWarnings("deprecation")
    private void openLoginScreen() {
        startActivity(new Intent(WelcomeActivity.this, LoginActivity.class));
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
