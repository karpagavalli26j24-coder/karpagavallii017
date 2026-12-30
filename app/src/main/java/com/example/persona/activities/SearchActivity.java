package com.example.persona.activities;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.persona.R;
import com.example.persona.adapter.PersonalityAdapter;
import com.example.persona.database.ArchiveStore;
import com.example.persona.models.Personality;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;

import java.util.List;

public class SearchActivity extends AppCompatActivity {

    private View rootView;
    private TextInputEditText etSearch;
    private ChipGroup chipGroup;
    private TextView tvStatus;
    private View cardEmpty;

    private ArchiveStore archiveStore;
    private List<Personality> allPersonalities;
    private PersonalityAdapter adapter;

    private String selectedCategory = ArchiveStore.CATEGORY_ALL;
    private String currentQuery = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search);

        archiveStore = new ArchiveStore(this);
        allPersonalities = archiveStore.getAllPersonalities();

        rootView = findViewById(R.id.search_root);
        ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bindViews();
        setupRecyclerView();
        setupListeners();
        refreshResults();

        etSearch.requestFocus();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) {
            refreshResults();
        }
    }

    private void bindViews() {
        etSearch = findViewById(R.id.et_search_page);
        chipGroup = findViewById(R.id.chip_group_search_categories);
        tvStatus = findViewById(R.id.tv_search_status);
        cardEmpty = findViewById(R.id.card_search_empty);
    }

    private void setupRecyclerView() {
        adapter = new PersonalityAdapter(new PersonalityAdapter.OnPersonalityActionListener() {
            @Override
            public void onFavoriteClicked(Personality personality) {
                boolean added = archiveStore.toggleFavorite(personality.getId());
                int msgRes = added ? R.string.msg_favorite_added : R.string.msg_favorite_removed;
                Snackbar.make(rootView, getString(msgRes, personality.getName()), Snackbar.LENGTH_SHORT).show();
                refreshResults();
            }

            @Override
            public void onCardClicked(Personality personality) {
                openPersonalityDetails(personality);
            }
        });
        RecyclerView rv = findViewById(R.id.rv_search_results);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);
    }

    private void setupListeners() {
        findViewById(R.id.btn_search_back).setOnClickListener(v -> finishWithTransition());

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                currentQuery = s == null ? "" : s.toString();
                refreshResults();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        etSearch.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                hideKeyboard();
                refreshResults();
                return true;
            }
            return false;
        });

        chipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) {
                selectedCategory = ArchiveStore.CATEGORY_ALL;
            } else {
                selectedCategory = mapChipToCategory(checkedIds.get(0));
            }
            refreshResults();
        });

        findViewById(R.id.btn_reset_search).setOnClickListener(v -> resetSearch());

        bindQuickSuggestion(R.id.quick_kalam, R.string.quick_kalam);
        bindQuickSuggestion(R.id.quick_gandhi, R.string.quick_gandhi);
        bindQuickSuggestion(R.id.quick_raman, R.string.quick_raman);
        bindQuickSuggestion(R.id.quick_lovelace, R.string.quick_lovelace);
        bindQuickSuggestion(R.id.quick_tagore, R.string.quick_tagore);
        bindQuickSuggestion(R.id.quick_mandela, R.string.quick_mandela);
    }

    private void bindQuickSuggestion(int viewId, int textRes) {
        findViewById(viewId).setOnClickListener(v -> {
            String term = getString(textRes);
            chipGroup.check(R.id.search_chip_all);
            etSearch.setText(term);
            etSearch.setSelection(term.length());
            hideKeyboard();
        });
    }

    private void resetSearch() {
        selectedCategory = ArchiveStore.CATEGORY_ALL;
        currentQuery = "";
        chipGroup.check(R.id.search_chip_all);
        etSearch.setText("");
        refreshResults();
    }

    private void refreshResults() {
        List<Personality> results = ArchiveStore.filterPersonalities(
                allPersonalities, selectedCategory, currentQuery
        );
        adapter.submitData(results, archiveStore.getFavoriteIds());

        String trimmedQuery = currentQuery.trim();
        if (!trimmedQuery.isEmpty()) {
            tvStatus.setText(getString(R.string.format_search_results_for, results.size(), trimmedQuery));
        } else if (!ArchiveStore.CATEGORY_ALL.equalsIgnoreCase(selectedCategory)) {
            tvStatus.setText(getString(R.string.format_search_results_category, results.size(), selectedCategory));
        } else {
            tvStatus.setText(getString(R.string.format_results_count, results.size()));
        }

        cardEmpty.setVisibility(results.isEmpty() ? View.VISIBLE : View.GONE);
    }

    @SuppressWarnings("deprecation")
    private void openPersonalityDetails(Personality personality) {
        Intent intent = new Intent(SearchActivity.this, PersonalityDetailActivity.class);
        intent.putExtra(PersonalityDetailActivity.EXTRA_PERSONALITY_ID, personality.getId());
        startActivity(intent);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            overrideActivityTransition(OVERRIDE_TRANSITION_OPEN, R.anim.fade_in, R.anim.fade_out);
        } else {
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        }
    }

    @SuppressWarnings("deprecation")
    private void finishWithTransition() {
        finish();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            overrideActivityTransition(OVERRIDE_TRANSITION_CLOSE, R.anim.fade_in, R.anim.fade_out);
        } else {
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        }
    }

    private void hideKeyboard() {
        View focus = getCurrentFocus();
        if (focus != null) {
            InputMethodManager imm = getSystemService(InputMethodManager.class);
            if (imm != null) {
                imm.hideSoftInputFromWindow(focus.getWindowToken(), 0);
            }
        }
    }

    private static String mapChipToCategory(int chipId) {
        if (chipId == R.id.search_chip_indian_leaders) {
            return ArchiveStore.CATEGORY_INDIAN_LEADERS;
        } else if (chipId == R.id.search_chip_freedom_fighters) {
            return ArchiveStore.CATEGORY_FREEDOM_FIGHTERS;
        } else if (chipId == R.id.search_chip_scientists) {
            return ArchiveStore.CATEGORY_SCIENTISTS;
        } else if (chipId == R.id.search_chip_writers) {
            return ArchiveStore.CATEGORY_WRITERS;
        } else if (chipId == R.id.search_chip_social_reformers) {
            return ArchiveStore.CATEGORY_SOCIAL_REFORMERS;
        } else if (chipId == R.id.search_chip_world_leaders) {
            return ArchiveStore.CATEGORY_WORLD_LEADERS;
        }
        return ArchiveStore.CATEGORY_ALL;
    }
}
