package com.example.persona.activities;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.persona.R;
import com.example.persona.adapter.CategoryAdapter;
import com.example.persona.adapter.LearningAdapter;
import com.example.persona.adapter.PersonalityAdapter;
import com.example.persona.database.ArchiveStore;
import com.example.persona.database.AuthManager;
import com.example.persona.models.LearningModule;
import com.example.persona.models.Personality;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;

import java.util.List;
import java.util.Locale;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    private AuthManager authManager;
    private ArchiveStore archiveStore;

    private View rootView;
    private View tabHome;
    private View tabCategories;
    private View tabFavorites;
    private View tabLearning;
    private View tabProfile;
    private BottomNavigationView bottomNav;

    // Home views
    private TextView tvWelcomeGreeting;
    private TextView tvResultsCount;
    private View layoutActiveFilter;
    private TextView tvActiveFilter;
    private View cardHomeEmpty;
    private TextInputEditText etSearch;
    private ChipGroup chipGroupCategories;
    private PersonalityAdapter homeAdapter;

    // Categories adapter
    private CategoryAdapter categoryAdapter;

    // Favorites views
    private View cardFavoritesEmpty;
    private PersonalityAdapter favoritesAdapter;

    // Learning views
    private TextView tvLearningProgress;
    private LinearProgressIndicator progressLearning;
    private LearningAdapter learningAdapter;

    // Profile views
    private TextView tvProfileInitials;
    private TextView tvProfileName;
    private TextView tvProfileEmail;
    private TextView tvStatFavorites;
    private TextView tvStatLessons;

    private List<Personality> allPersonalities;
    private List<LearningModule> allLearningModules;
    private String selectedCategory = ArchiveStore.CATEGORY_ALL;
    private String selectedSort = ArchiveStore.SORT_DEFAULT;
    private String currentQuery = "";
    private boolean updatingChipsFromNav = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        authManager = new AuthManager(this);
        archiveStore = new ArchiveStore(this);
        allPersonalities = archiveStore.getAllPersonalities();
        allLearningModules = archiveStore.getLearningModules();
        selectedCategory = archiveStore.getSelectedCategory();
        selectedSort = archiveStore.getSortOption();

        rootView = findViewById(R.id.main);
        bottomNav = findViewById(R.id.bottom_navigation);

        ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
            bottomNav.setPadding(0, 0, 0, systemBars.bottom);
            return insets;
        });

        bindViews();
        syncCategoryChip(selectedCategory);
        setupRecyclerViews();
        setupListeners();
        setupBackNavigation();
        populateUserHeader();
        refreshAllTabs();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (homeAdapter != null) {
            refreshHomeList();
            refreshFavoritesList();
            refreshProfileStats();
        }
    }

    private void bindViews() {
        tabHome = findViewById(R.id.tab_home);
        tabCategories = findViewById(R.id.tab_categories);
        tabFavorites = findViewById(R.id.tab_favorites);
        tabLearning = findViewById(R.id.tab_learning);
        tabProfile = findViewById(R.id.tab_profile);

        tvWelcomeGreeting = findViewById(R.id.tv_welcome_greeting);
        tvResultsCount = findViewById(R.id.tv_results_count);
        layoutActiveFilter = findViewById(R.id.layout_active_filter);
        tvActiveFilter = findViewById(R.id.tv_active_filter);
        cardHomeEmpty = findViewById(R.id.card_home_empty);
        etSearch = findViewById(R.id.et_search);
        chipGroupCategories = findViewById(R.id.chip_group_categories);

        cardFavoritesEmpty = findViewById(R.id.card_favorites_empty);

        tvLearningProgress = findViewById(R.id.tv_learning_progress);
        progressLearning = findViewById(R.id.progress_learning);

        tvProfileInitials = findViewById(R.id.tv_profile_initials);
        tvProfileName = findViewById(R.id.tv_profile_name);
        tvProfileEmail = findViewById(R.id.tv_profile_email);
        tvStatFavorites = findViewById(R.id.tv_stat_favorites);
        tvStatLessons = findViewById(R.id.tv_stat_lessons);
    }

    private void setupRecyclerViews() {
        PersonalityAdapter.OnPersonalityActionListener personalityListener =
                new PersonalityAdapter.OnPersonalityActionListener() {
                    @Override
                    public void onFavoriteClicked(Personality personality) {
                        boolean added = archiveStore.toggleFavorite(personality.getId());
                        int msgRes = added ? R.string.msg_favorite_added : R.string.msg_favorite_removed;
                        Snackbar.make(rootView, getString(msgRes, personality.getName()), Snackbar.LENGTH_SHORT).show();
                        refreshHomeList();
                        refreshFavoritesList();
                        refreshProfileStats();
                    }

                    @Override
                    public void onCardClicked(Personality personality) {
                        openPersonalityDetails(personality);
                    }
                };

        homeAdapter = new PersonalityAdapter(personalityListener);
        RecyclerView rvHome = findViewById(R.id.rv_personalities);
        rvHome.setLayoutManager(new LinearLayoutManager(this));
        rvHome.setAdapter(homeAdapter);

        categoryAdapter = new CategoryAdapter(category -> {
            selectedCategory = category.getKey();
            archiveStore.saveSelectedCategory(selectedCategory);
            currentQuery = "";
            etSearch.setText("");
            syncCategoryChip(selectedCategory);
            refreshHomeList();
            bottomNav.setSelectedItemId(R.id.nav_home);
        });
        RecyclerView rvCategories = findViewById(R.id.rv_categories);
        rvCategories.setLayoutManager(new LinearLayoutManager(this));
        rvCategories.setAdapter(categoryAdapter);

        favoritesAdapter = new PersonalityAdapter(personalityListener);
        RecyclerView rvFavorites = findViewById(R.id.rv_favorites);
        rvFavorites.setLayoutManager(new LinearLayoutManager(this));
        rvFavorites.setAdapter(favoritesAdapter);

        learningAdapter = new LearningAdapter(module -> {
            archiveStore.toggleLessonCompleted(module.getId());
            refreshLearningList();
            refreshProfileStats();
        });
        RecyclerView rvLearning = findViewById(R.id.rv_learning);
        rvLearning.setLayoutManager(new LinearLayoutManager(this));
        rvLearning.setAdapter(learningAdapter);
    }

    private void setupListeners() {
        bottomNav.setOnItemSelectedListener(item -> {
            showTab(item.getItemId());
            return true;
        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                currentQuery = s == null ? "" : s.toString();
                refreshHomeList();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        chipGroupCategories.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (updatingChipsFromNav) {
                return;
            }
            if (checkedIds.isEmpty()) {
                selectedCategory = ArchiveStore.CATEGORY_ALL;
            } else {
                selectedCategory = mapChipIdToCategory(checkedIds.get(0));
            }
            archiveStore.saveSelectedCategory(selectedCategory);
            refreshHomeList();
        });

        findViewById(R.id.btn_sort_filter).setOnClickListener(v -> showSortDialog());
        findViewById(R.id.btn_clear_saved_filter).setOnClickListener(v -> resetAllFilters());

        findViewById(R.id.btn_browse_home).setOnClickListener(
                v -> bottomNav.setSelectedItemId(R.id.nav_home)
        );
        findViewById(R.id.btn_open_search_home).setOnClickListener(v -> openSearchScreen());
        findViewById(R.id.btn_open_search_categories).setOnClickListener(v -> openSearchScreen());
        findViewById(R.id.btn_reset_home_search).setOnClickListener(v -> resetAllFilters());
        findViewById(R.id.card_stat_favorites).setOnClickListener(
                v -> bottomNav.setSelectedItemId(R.id.nav_favorites)
        );
        findViewById(R.id.card_stat_lessons).setOnClickListener(
                v -> bottomNav.setSelectedItemId(R.id.nav_learning)
        );
        findViewById(R.id.btn_logout).setOnClickListener(v -> confirmLogout());
    }

    private void setupBackNavigation() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (bottomNav.getSelectedItemId() != R.id.nav_home) {
                    bottomNav.setSelectedItemId(R.id.nav_home);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    private void showTab(int itemId) {
        tabHome.setVisibility(View.GONE);
        tabCategories.setVisibility(View.GONE);
        tabFavorites.setVisibility(View.GONE);
        tabLearning.setVisibility(View.GONE);
        tabProfile.setVisibility(View.GONE);

        View target;
        if (itemId == R.id.nav_categories) {
            target = tabCategories;
        } else if (itemId == R.id.nav_favorites) {
            target = tabFavorites;
        } else if (itemId == R.id.nav_learning) {
            target = tabLearning;
        } else if (itemId == R.id.nav_profile) {
            target = tabProfile;
        } else {
            target = tabHome;
        }

        target.setVisibility(View.VISIBLE);
        target.startAnimation(AnimationUtils.loadAnimation(this, R.anim.fade_in));
    }

    private void syncCategoryChip(String category) {
        updatingChipsFromNav = true;
        int chipId = R.id.chip_all;
        if (ArchiveStore.CATEGORY_INDIAN_LEADERS.equalsIgnoreCase(category)) {
            chipId = R.id.chip_indian_leaders;
        } else if (ArchiveStore.CATEGORY_FREEDOM_FIGHTERS.equalsIgnoreCase(category)) {
            chipId = R.id.chip_freedom_fighters;
        } else if (ArchiveStore.CATEGORY_SCIENTISTS.equalsIgnoreCase(category)) {
            chipId = R.id.chip_scientists;
        } else if (ArchiveStore.CATEGORY_WRITERS.equalsIgnoreCase(category)) {
            chipId = R.id.chip_writers;
        } else if (ArchiveStore.CATEGORY_SOCIAL_REFORMERS.equalsIgnoreCase(category)) {
            chipId = R.id.chip_social_reformers;
        } else if (ArchiveStore.CATEGORY_WORLD_LEADERS.equalsIgnoreCase(category)) {
            chipId = R.id.chip_world_leaders;
        }
        chipGroupCategories.check(chipId);
        updatingChipsFromNav = false;
    }

    private void populateUserHeader() {
        String name = getIntent().getStringExtra("user_name");
        if (name == null || name.trim().isEmpty()) {
            name = authManager.getCurrentUserName();
        }
        String email = getIntent().getStringExtra("user_email");
        if (email == null || email.trim().isEmpty()) {
            email = authManager.getCurrentUserEmail();
        }

        if (name == null || name.trim().isEmpty()) {
            name = AuthManager.DEMO_NAME;
        }
        if (email == null || email.trim().isEmpty()) {
            email = AuthManager.DEMO_EMAIL;
        }

        String firstName = name.trim().split("\\s+")[0];
        tvWelcomeGreeting.setText(getString(R.string.home_greeting_named, firstName));
        tvProfileName.setText(name);
        tvProfileEmail.setText(email);
        tvProfileInitials.setText(buildInitials(name));
    }

    private void refreshAllTabs() {
        refreshHomeList();
        refreshCategoriesList();
        refreshFavoritesList();
        refreshLearningList();
        refreshProfileStats();
    }

    private void resetAllFilters() {
        selectedCategory = ArchiveStore.CATEGORY_ALL;
        selectedSort = ArchiveStore.SORT_DEFAULT;
        currentQuery = "";
        archiveStore.resetFilters();
        syncCategoryChip(selectedCategory);
        etSearch.setText("");
        refreshHomeList();
        Snackbar.make(rootView, R.string.msg_filters_reset, Snackbar.LENGTH_SHORT).show();
    }

    private void showSortDialog() {
        final String[] keys = {
                ArchiveStore.SORT_DEFAULT,
                ArchiveStore.SORT_NAME_ASC,
                ArchiveStore.SORT_NAME_DESC,
                ArchiveStore.SORT_CATEGORY,
                ArchiveStore.SORT_FAVORITES_FIRST
        };
        final String[] labels = {
                getString(R.string.sort_default),
                getString(R.string.sort_name_asc),
                getString(R.string.sort_name_desc),
                getString(R.string.sort_category),
                getString(R.string.sort_favorites_first)
        };

        int checkedIndex = 0;
        for (int i = 0; i < keys.length; i++) {
            if (keys[i].equals(selectedSort)) {
                checkedIndex = i;
                break;
            }
        }

        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.dialog_sort_title)
                .setSingleChoiceItems(labels, checkedIndex, (dialog, which) -> {
                    selectedSort = keys[which];
                    archiveStore.saveSortOption(selectedSort);
                    refreshHomeList();
                    dialog.dismiss();
                    Snackbar.make(
                            rootView,
                            getString(R.string.msg_filter_saved, labels[which]),
                            Snackbar.LENGTH_SHORT
                    ).show();
                })
                .setNeutralButton(R.string.action_reset_filters, (dialog, which) -> resetAllFilters())
                .setNegativeButton(R.string.action_cancel, null)
                .show();
    }

    private String getSortLabel(String key) {
        if (ArchiveStore.SORT_NAME_ASC.equals(key)) {
            return getString(R.string.sort_name_asc);
        } else if (ArchiveStore.SORT_NAME_DESC.equals(key)) {
            return getString(R.string.sort_name_desc);
        } else if (ArchiveStore.SORT_CATEGORY.equals(key)) {
            return getString(R.string.sort_category);
        } else if (ArchiveStore.SORT_FAVORITES_FIRST.equals(key)) {
            return getString(R.string.sort_favorites_first);
        }
        return getString(R.string.sort_default);
    }

    private void refreshHomeList() {
        Set<String> favIds = archiveStore.getFavoriteIds();
        List<Personality> filtered = ArchiveStore.filterPersonalities(
                allPersonalities, selectedCategory, currentQuery
        );
        List<Personality> sorted = ArchiveStore.sortPersonalities(
                filtered, selectedSort, favIds
        );
        homeAdapter.submitData(sorted, favIds);
        tvResultsCount.setText(getString(R.string.format_results_count, sorted.size()));
        cardHomeEmpty.setVisibility(sorted.isEmpty() ? View.VISIBLE : View.GONE);

        boolean hasCustomFilter = !ArchiveStore.CATEGORY_ALL.equalsIgnoreCase(selectedCategory)
                || !ArchiveStore.SORT_DEFAULT.equals(selectedSort);
        if (hasCustomFilter) {
            layoutActiveFilter.setVisibility(View.VISIBLE);
            tvActiveFilter.setText(getString(
                    R.string.format_active_filter,
                    selectedCategory,
                    getSortLabel(selectedSort)
            ));
        } else {
            layoutActiveFilter.setVisibility(View.GONE);
        }
    }

    private void refreshCategoriesList() {
        categoryAdapter.submitData(archiveStore.getCategories());
    }

    private void refreshFavoritesList() {
        List<Personality> favorites = archiveStore.getFavoritePersonalities();
        favoritesAdapter.submitData(favorites, archiveStore.getFavoriteIds());
        cardFavoritesEmpty.setVisibility(favorites.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private void refreshLearningList() {
        Set<String> completed = archiveStore.getCompletedLessonIds();
        learningAdapter.submitData(allLearningModules, completed);
        int total = allLearningModules.size();
        int done = completed.size();
        tvLearningProgress.setText(getString(R.string.format_learning_progress, done, total));
        int percent = total == 0 ? 0 : Math.round((done * 100f) / total);
        progressLearning.setProgressCompat(percent, true);
    }

    private void refreshProfileStats() {
        tvStatFavorites.setText(String.valueOf(archiveStore.getFavoriteIds().size()));
        tvStatLessons.setText(String.valueOf(archiveStore.getCompletedLessonIds().size()));
    }

    @SuppressWarnings("deprecation")
    private void openSearchScreen() {
        startActivity(new Intent(MainActivity.this, SearchActivity.class));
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

    @SuppressWarnings("deprecation")
    private void openPersonalityDetails(Personality personality) {
        Intent intent = new Intent(MainActivity.this, PersonalityDetailActivity.class);
        intent.putExtra(PersonalityDetailActivity.EXTRA_PERSONALITY_ID, personality.getId());
        startActivity(intent);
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

    private void confirmLogout() {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.dialog_sign_out_title)
                .setMessage(R.string.dialog_sign_out_message)
                .setNegativeButton(R.string.action_cancel, null)
                .setPositiveButton(R.string.action_sign_out, (dialog, which) -> performLogout())
                .show();
    }

    @SuppressWarnings("deprecation")
    private void performLogout() {
        authManager.logout();
        Intent intent = new Intent(MainActivity.this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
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

    private static String mapChipIdToCategory(int chipId) {
        if (chipId == R.id.chip_indian_leaders) {
            return ArchiveStore.CATEGORY_INDIAN_LEADERS;
        } else if (chipId == R.id.chip_freedom_fighters) {
            return ArchiveStore.CATEGORY_FREEDOM_FIGHTERS;
        } else if (chipId == R.id.chip_scientists) {
            return ArchiveStore.CATEGORY_SCIENTISTS;
        } else if (chipId == R.id.chip_writers) {
            return ArchiveStore.CATEGORY_WRITERS;
        } else if (chipId == R.id.chip_social_reformers) {
            return ArchiveStore.CATEGORY_SOCIAL_REFORMERS;
        } else if (chipId == R.id.chip_world_leaders) {
            return ArchiveStore.CATEGORY_WORLD_LEADERS;
        }
        return ArchiveStore.CATEGORY_ALL;
    }

    private static String buildInitials(String name) {
        String[] parts = name.trim().split("\\s+");
        if (parts.length >= 2 && !parts[0].isEmpty() && !parts[1].isEmpty()) {
            return ("" + parts[0].charAt(0) + parts[1].charAt(0)).toUpperCase(Locale.US);
        }
        if (parts.length == 1 && !parts[0].isEmpty()) {
            int end = Math.min(2, parts[0].length());
            return parts[0].substring(0, end).toUpperCase(Locale.US);
        }
        return "P";
    }
}
