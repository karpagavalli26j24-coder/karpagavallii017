package com.example.persona.activities;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.persona.R;
import com.example.persona.adapter.TimelineAdapter;
import com.example.persona.database.ArchiveStore;
import com.example.persona.models.Biography;
import com.example.persona.models.Personality;
import com.example.persona.models.TimelineEvent;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.snackbar.Snackbar;

import java.util.List;
import java.util.Locale;

public class PersonalityDetailActivity extends AppCompatActivity {

    public static final String EXTRA_PERSONALITY_ID = "extra_personality_id";

    private View rootView;
    private ImageButton btnFavoriteTop;
    private MaterialButton btnSaveFavorite;
    private ArchiveStore archiveStore;
    private Personality personality;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_personality_detail);

        archiveStore = new ArchiveStore(this);
        rootView = findViewById(R.id.detail_root);

        ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String id = getIntent().getStringExtra(EXTRA_PERSONALITY_ID);
        personality = archiveStore.findById(id);
        if (personality == null) {
            finish();
            return;
        }

        btnFavoriteTop = findViewById(R.id.btn_favorite_top);
        btnSaveFavorite = findViewById(R.id.btn_save_favorite);

        bindPersonality();
        attachListeners();
        updateFavoriteUi();
    }

    private void bindPersonality() {
        ImageView ivPortrait = findViewById(R.id.iv_profile_portrait);
        TextView tvTitle = findViewById(R.id.tv_profile_title);
        TextView tvRole = findViewById(R.id.tv_profile_role);
        TextView tvCategory = findViewById(R.id.tv_profile_category_badge);
        TextView tvBirthDate = findViewById(R.id.tv_birth_date);
        TextView tvDeathDate = findViewById(R.id.tv_death_date);
        TextView tvSummary = findViewById(R.id.tv_profile_summary);
        TextView tvEarlyLife = findViewById(R.id.tv_early_life);
        TextView tvEducation = findViewById(R.id.tv_education);
        TextView tvAchievements = findViewById(R.id.tv_achievements);
        TextView tvContributions = findViewById(R.id.tv_contributions);
        TextView tvImportance = findViewById(R.id.tv_historical_importance);
        TextView tvQuote = findViewById(R.id.tv_profile_quote);

        ivPortrait.setImageResource(personality.getPhotoRes());
        ivPortrait.setContentDescription(personality.getName());
        tvTitle.setText(personality.getName());
        tvRole.setText(personality.getRole());
        tvCategory.setText(personality.getCategory().toUpperCase(Locale.US));
        tvBirthDate.setText(personality.getBirthDate());
        tvDeathDate.setText(personality.getDeathDate());
        tvSummary.setText(personality.getSummary());

        Biography biography = archiveStore.getBiography(personality.getId());
        if (biography != null) {
            tvEarlyLife.setText(biography.getEarlyLife());
            tvEducation.setText(biography.getEducation());
            tvAchievements.setText(biography.getAchievements());
            tvContributions.setText(biography.getContributions());
            tvImportance.setText(biography.getHistoricalImportance());
        } else {
            tvImportance.setText(personality.getHistoricalImportance());
        }

        tvQuote.setText(getString(R.string.format_quote, personality.getQuote()));

        List<TimelineEvent> timelineEvents = archiveStore.getTimeline(personality.getId());
        TimelineAdapter timelineAdapter = new TimelineAdapter();
        RecyclerView rvTimeline = findViewById(R.id.rv_timeline);
        rvTimeline.setLayoutManager(new LinearLayoutManager(this));
        rvTimeline.setAdapter(timelineAdapter);
        timelineAdapter.submitData(timelineEvents);
    }

    private void attachListeners() {
        findViewById(R.id.btn_back).setOnClickListener(v -> finishWithTransition());
        btnFavoriteTop.setOnClickListener(v -> toggleFavorite());
        btnSaveFavorite.setOnClickListener(v -> toggleFavorite());
        findViewById(R.id.btn_share_top).setOnClickListener(v -> shareProfile());
        findViewById(R.id.btn_share_profile).setOnClickListener(v -> shareProfile());
    }

    private void toggleFavorite() {
        boolean added = archiveStore.toggleFavorite(personality.getId());
        updateFavoriteUi();
        int msgRes = added ? R.string.msg_favorite_added : R.string.msg_favorite_removed;
        Snackbar.make(rootView, getString(msgRes, personality.getName()), Snackbar.LENGTH_SHORT).show();
    }

    private void updateFavoriteUi() {
        boolean isFav = archiveStore.isFavorite(personality.getId());
        int iconRes = isFav ? R.drawable.ic_favorite_filled : R.drawable.ic_favorite_outline;
        btnFavoriteTop.setImageResource(iconRes);
        btnSaveFavorite.setIconResource(iconRes);
        btnSaveFavorite.setText(isFav ? R.string.action_saved_favorite : R.string.action_save_favorite);
    }

    private void shareProfile() {
        String shareText = getString(
                R.string.format_share_text,
                personality.getName(),
                personality.getBirthDate(),
                personality.getDeathDate(),
                personality.getSummary(),
                personality.getHistoricalImportance(),
                personality.getQuote()
        );
        Intent sendIntent = new Intent(Intent.ACTION_SEND);
        sendIntent.setType("text/plain");
        sendIntent.putExtra(Intent.EXTRA_SUBJECT, personality.getName());
        sendIntent.putExtra(Intent.EXTRA_TEXT, shareText);
        startActivity(Intent.createChooser(sendIntent, getString(R.string.share_chooser_title)));
    }

    @SuppressWarnings("deprecation")
    private void finishWithTransition() {
        finish();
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
