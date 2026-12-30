package com.example.persona.database;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.persona.R;
import com.example.persona.models.CategoryItem;
import com.example.persona.models.LearningModule;
import com.example.persona.models.Personality;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Local store providing historical personalities, learning journeys,
 * favorites persistence, and search/category filtering.
 */
public class ArchiveStore {

    public static final String CATEGORY_ALL = "All";
    public static final String CATEGORY_LEADERS = "Leaders";
    public static final String CATEGORY_SCHOLARS = "Scholars";
    public static final String CATEGORY_SCIENTISTS = "Scientists";
    public static final String CATEGORY_ARTISTS = "Artists";

    private static final String PREFS_NAME = "persona_archive_prefs";
    private static final String KEY_FAVORITES = "favorite_ids";
    private static final String KEY_COMPLETED_LESSONS = "completed_lesson_ids";

    private final SharedPreferences prefs;
    private final List<Personality> personalities;
    private final List<LearningModule> learningModules;

    public ArchiveStore(Context context) {
        this.prefs = context.getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        this.personalities = buildPersonalities();
        this.learningModules = buildLearningModules();
    }

    public List<Personality> getAllPersonalities() {
        return new ArrayList<>(personalities);
    }

    public List<LearningModule> getLearningModules() {
        return new ArrayList<>(learningModules);
    }

    public List<CategoryItem> getCategories() {
        List<CategoryItem> list = new ArrayList<>();
        list.add(new CategoryItem(
                CATEGORY_ALL,
                "All Figures",
                "Browse the complete historical personalities archive.",
                R.drawable.ic_compass,
                countByCategory(personalities, CATEGORY_ALL)
        ));
        list.add(new CategoryItem(
                CATEGORY_LEADERS,
                CATEGORY_LEADERS,
                "Rulers, visionaries, and changemakers across nations.",
                R.drawable.ic_hourglass,
                countByCategory(personalities, CATEGORY_LEADERS)
        ));
        list.add(new CategoryItem(
                CATEGORY_SCHOLARS,
                CATEGORY_SCHOLARS,
                "Philosophers, poets, and teachers of timeless wisdom.",
                R.drawable.ic_scroll,
                countByCategory(personalities, CATEGORY_SCHOLARS)
        ));
        list.add(new CategoryItem(
                CATEGORY_SCIENTISTS,
                CATEGORY_SCIENTISTS,
                "Pioneers of discovery, astronomy, and mathematics.",
                R.drawable.ic_compass,
                countByCategory(personalities, CATEGORY_SCIENTISTS)
        ));
        list.add(new CategoryItem(
                CATEGORY_ARTISTS,
                CATEGORY_ARTISTS,
                "Master painters, polymaths, and cultural icons.",
                R.drawable.ic_quill,
                countByCategory(personalities, CATEGORY_ARTISTS)
        ));
        return list;
    }

    public static int countByCategory(List<Personality> source, String category) {
        if (category == null || CATEGORY_ALL.equalsIgnoreCase(category.trim())) {
            return source.size();
        }
        int count = 0;
        for (Personality p : source) {
            if (p.getCategory().equalsIgnoreCase(category.trim())) {
                count++;
            }
        }
        return count;
    }

    public Set<String> getFavoriteIds() {
        return new HashSet<>(prefs.getStringSet(KEY_FAVORITES, new HashSet<>()));
    }

    public boolean isFavorite(String id) {
        return getFavoriteIds().contains(id);
    }

    public boolean toggleFavorite(String id) {
        Set<String> favorites = getFavoriteIds();
        boolean added;
        if (favorites.contains(id)) {
            favorites.remove(id);
            added = false;
        } else {
            favorites.add(id);
            added = true;
        }
        prefs.edit().putStringSet(KEY_FAVORITES, favorites).apply();
        return added;
    }

    public List<Personality> getFavoritePersonalities() {
        Set<String> favorites = getFavoriteIds();
        List<Personality> result = new ArrayList<>();
        for (Personality p : personalities) {
            if (favorites.contains(p.getId())) {
                result.add(p);
            }
        }
        return result;
    }

    public Set<String> getCompletedLessonIds() {
        return new HashSet<>(prefs.getStringSet(KEY_COMPLETED_LESSONS, new HashSet<>()));
    }

    public boolean isLessonCompleted(String id) {
        return getCompletedLessonIds().contains(id);
    }

    public boolean toggleLessonCompleted(String id) {
        Set<String> completed = getCompletedLessonIds();
        boolean nowDone;
        if (completed.contains(id)) {
            completed.remove(id);
            nowDone = false;
        } else {
            completed.add(id);
            nowDone = true;
        }
        prefs.edit().putStringSet(KEY_COMPLETED_LESSONS, completed).apply();
        return nowDone;
    }

    public static List<Personality> filterPersonalities(
            List<Personality> source,
            String category,
            String query
    ) {
        List<Personality> filtered = new ArrayList<>();
        String normalizedCategory = category == null ? CATEGORY_ALL : category.trim();
        String normalizedQuery = query == null ? "" : query.trim().toLowerCase(Locale.US);

        for (Personality p : source) {
            boolean matchesCategory = CATEGORY_ALL.equalsIgnoreCase(normalizedCategory)
                    || p.getCategory().equalsIgnoreCase(normalizedCategory);
            if (!matchesCategory) {
                continue;
            }
            if (normalizedQuery.isEmpty() || matchesQuery(p, normalizedQuery)) {
                filtered.add(p);
            }
        }
        return filtered;
    }

    private static boolean matchesQuery(Personality p, String q) {
        return p.getName().toLowerCase(Locale.US).contains(q)
                || p.getRole().toLowerCase(Locale.US).contains(q)
                || p.getEra().toLowerCase(Locale.US).contains(q)
                || p.getCategory().toLowerCase(Locale.US).contains(q)
                || p.getSummary().toLowerCase(Locale.US).contains(q);
    }

    private static List<Personality> buildPersonalities() {
        List<Personality> list = new ArrayList<>();
        list.add(new Personality(
                "ada_lovelace",
                "Ada Lovelace",
                "Mathematician & Pioneer",
                "1815 – 1852",
                CATEGORY_SCIENTISTS,
                "Wrote the first published algorithm intended for Charles Babbage's Analytical Engine.",
                "That brain of mine is something more than merely mortal; as time will show.",
                "AL",
                R.color.persona_tertiary
        ));
        list.add(new Personality(
                "thiruvalluvar",
                "Thiruvalluvar",
                "Poet & Philosopher",
                "c. 1st–5th Century CE",
                CATEGORY_SCHOLARS,
                "Author of the Thirukkural, a timeless Tamil treatise on virtue, wealth, and love.",
                "Wealth of knowledge is the greatest wealth; all else fades away.",
                "TV",
                R.color.persona_secondary
        ));
        list.add(new Personality(
                "leonardo_da_vinci",
                "Leonardo da Vinci",
                "Renaissance Polymath",
                "1452 – 1519",
                CATEGORY_ARTISTS,
                "Mastered painting, anatomy, engineering, and flight studies in Renaissance Italy.",
                "Learning never exhausts the mind.",
                "LD",
                R.color.persona_primary
        ));
        list.add(new Personality(
                "rani_lakshmibai",
                "Rani Lakshmibai",
                "Queen & Freedom Fighter",
                "1828 – 1858",
                CATEGORY_LEADERS,
                "Led Jhansi with courage and became an enduring symbol of resistance and leadership.",
                "We fight for independence, with honor guiding every step.",
                "RL",
                R.color.persona_primary
        ));
        list.add(new Personality(
                "marie_curie",
                "Marie Curie",
                "Physicist & Chemist",
                "1867 – 1934",
                CATEGORY_SCIENTISTS,
                "First person to win two Nobel Prizes across distinct scientific disciplines.",
                "Nothing in life is to be feared, it is only to be understood.",
                "MC",
                R.color.persona_tertiary
        ));
        list.add(new Personality(
                "hypatia",
                "Hypatia of Alexandria",
                "Astronomer & Philosopher",
                "c. 355 – 415 CE",
                CATEGORY_SCHOLARS,
                "Celebrated teacher of mathematics and astronomy in late antique Alexandria.",
                "Reserve your right to think, for even to think wrongly is better than not to think at all.",
                "HA",
                R.color.persona_secondary
        ));
        list.add(new Personality(
                "apj_kalam",
                "A. P. J. Abdul Kalam",
                "Aerospace Scientist & President",
                "1931 – 2015",
                CATEGORY_LEADERS,
                "Known as the People's President, inspiring millions through science and education.",
                "Dream, dream, dream. Dreams transform into thoughts and thoughts result in action.",
                "AK",
                R.color.persona_primary
        ));
        list.add(new Personality(
                "frida_kahlo",
                "Frida Kahlo",
                "Painter & Cultural Icon",
                "1907 – 1954",
                CATEGORY_ARTISTS,
                "Transformed personal resilience and Mexican heritage into vivid, iconic portraits.",
                "Feet, what do I need you for when I have wings to fly?",
                "FK",
                R.color.persona_secondary
        ));
        list.add(new Personality(
                "aryabhata",
                "Aryabhata",
                "Mathematician & Astronomer",
                "476 – 550 CE",
                CATEGORY_SCIENTISTS,
                "Pioneered early concepts of zero, trigonometry, and planetary rotation.",
                "Truth shines with clarity through careful observation and reason.",
                "AR",
                R.color.persona_tertiary
        ));
        return list;
    }

    private static List<LearningModule> buildLearningModules() {
        List<LearningModule> list = new ArrayList<>();
        list.add(new LearningModule(
                "mod_ancient_wisdom",
                "Voices of Classical Antiquity",
                "Ancient Era",
                "8 min read",
                "Compare ethical philosophies and scholarship from Alexandria and Sangam Tamilakam.",
                R.drawable.ic_scroll
        ));
        list.add(new LearningModule(
                "mod_renaissance",
                "Art Meets Science",
                "Renaissance",
                "10 min read",
                "Discover how curiosity bridged anatomy, geometry, and masterpiece painting.",
                R.drawable.ic_quill
        ));
        list.add(new LearningModule(
                "mod_women_science",
                "Pioneers of Discovery",
                "Modern Era",
                "7 min read",
                "Follow Ada Lovelace and Marie Curie from early manuscripts to Nobel breakthroughs.",
                R.drawable.ic_compass
        ));
        list.add(new LearningModule(
                "mod_leaders",
                "Courage in Leadership",
                "19th–21st Century",
                "9 min read",
                "Reflect on vision, resilience, and public service across changing nations.",
                R.drawable.ic_hourglass
        ));
        return list;
    }
}
