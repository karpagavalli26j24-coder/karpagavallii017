package com.example.persona.database;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.persona.R;
import com.example.persona.models.Biography;
import com.example.persona.models.CategoryItem;
import com.example.persona.models.LearningModule;
import com.example.persona.models.Personality;
import com.example.persona.models.TimelineEvent;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Local store providing historical personalities, categories, learning journeys,
 * favorites persistence, and search/category filtering.
 */
public class ArchiveStore {

    public static final String CATEGORY_ALL = "All";
    public static final String CATEGORY_INDIAN_LEADERS = "Indian Leaders";
    public static final String CATEGORY_FREEDOM_FIGHTERS = "Freedom Fighters";
    public static final String CATEGORY_SCIENTISTS = "Scientists";
    public static final String CATEGORY_WRITERS = "Writers";
    public static final String CATEGORY_SOCIAL_REFORMERS = "Social Reformers";
    public static final String CATEGORY_WORLD_LEADERS = "World Leaders";

    public static final String SORT_DEFAULT = "default";
    public static final String SORT_NAME_ASC = "name_asc";
    public static final String SORT_NAME_DESC = "name_desc";
    public static final String SORT_CATEGORY = "category";
    public static final String SORT_FAVORITES_FIRST = "favorites_first";

    private static final String PREFS_NAME = "persona_archive_prefs";
    private static final String KEY_FAVORITES = "favorite_ids";
    private static final String KEY_COMPLETED_LESSONS = "completed_lesson_ids";
    private static final String KEY_SELECTED_CATEGORY = "selected_category_filter";
    private static final String KEY_SORT_OPTION = "selected_sort_option";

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

    public Personality findById(String id) {
        if (id == null) {
            return null;
        }
        for (Personality p : personalities) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    public Biography getBiography(String personalityId) {
        return BiographyData.getById(personalityId);
    }

    public List<TimelineEvent> getTimeline(String personalityId) {
        return TimelineData.getById(personalityId);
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
                CATEGORY_INDIAN_LEADERS,
                CATEGORY_INDIAN_LEADERS,
                "Statesmen, rulers, and visionary leaders of India.",
                R.drawable.ic_hourglass,
                countByCategory(personalities, CATEGORY_INDIAN_LEADERS)
        ));
        list.add(new CategoryItem(
                CATEGORY_FREEDOM_FIGHTERS,
                CATEGORY_FREEDOM_FIGHTERS,
                "Courageous voices who stood for independence and liberty.",
                R.drawable.ic_bookmark,
                countByCategory(personalities, CATEGORY_FREEDOM_FIGHTERS)
        ));
        list.add(new CategoryItem(
                CATEGORY_SCIENTISTS,
                CATEGORY_SCIENTISTS,
                "Pioneers of physics, mathematics, and discovery.",
                R.drawable.ic_compass,
                countByCategory(personalities, CATEGORY_SCIENTISTS)
        ));
        list.add(new CategoryItem(
                CATEGORY_WRITERS,
                CATEGORY_WRITERS,
                "Poets, playwrights, and authors of timeless literature.",
                R.drawable.ic_quill,
                countByCategory(personalities, CATEGORY_WRITERS)
        ));
        list.add(new CategoryItem(
                CATEGORY_SOCIAL_REFORMERS,
                CATEGORY_SOCIAL_REFORMERS,
                "Champions of equality, education, and human dignity.",
                R.drawable.ic_scroll,
                countByCategory(personalities, CATEGORY_SOCIAL_REFORMERS)
        ));
        list.add(new CategoryItem(
                CATEGORY_WORLD_LEADERS,
                CATEGORY_WORLD_LEADERS,
                "Influential figures who shaped global history.",
                R.drawable.ic_hourglass,
                countByCategory(personalities, CATEGORY_WORLD_LEADERS)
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

    public String getSelectedCategory() {
        return prefs.getString(KEY_SELECTED_CATEGORY, CATEGORY_ALL);
    }

    public void saveSelectedCategory(String category) {
        String value = (category == null || category.trim().isEmpty())
                ? CATEGORY_ALL
                : category.trim();
        prefs.edit().putString(KEY_SELECTED_CATEGORY, value).apply();
    }

    public String getSortOption() {
        return prefs.getString(KEY_SORT_OPTION, SORT_DEFAULT);
    }

    public void saveSortOption(String sortOption) {
        String value = (sortOption == null || sortOption.trim().isEmpty())
                ? SORT_DEFAULT
                : sortOption.trim();
        prefs.edit().putString(KEY_SORT_OPTION, value).apply();
    }

    public void resetFilters() {
        prefs.edit()
                .putString(KEY_SELECTED_CATEGORY, CATEGORY_ALL)
                .putString(KEY_SORT_OPTION, SORT_DEFAULT)
                .apply();
    }

    public static List<Personality> sortPersonalities(
            List<Personality> source,
            String sortOption,
            Set<String> favoriteIds
    ) {
        List<Personality> sorted = new ArrayList<>(source);
        String option = sortOption == null ? SORT_DEFAULT : sortOption.trim();
        Set<String> favs = favoriteIds == null ? new HashSet<>() : favoriteIds;

        switch (option) {
            case SORT_NAME_ASC:
                sorted.sort(Comparator.comparing(
                        p -> p.getName().toLowerCase(Locale.US)
                ));
                break;
            case SORT_NAME_DESC:
                sorted.sort((a, b) -> b.getName().toLowerCase(Locale.US)
                        .compareTo(a.getName().toLowerCase(Locale.US)));
                break;
            case SORT_CATEGORY:
                sorted.sort(Comparator
                        .comparing((Personality p) -> p.getCategory().toLowerCase(Locale.US))
                        .thenComparing(p -> p.getName().toLowerCase(Locale.US)));
                break;
            case SORT_FAVORITES_FIRST:
                sorted.sort((a, b) -> {
                    boolean aFav = favs.contains(a.getId());
                    boolean bFav = favs.contains(b.getId());
                    if (aFav != bFav) {
                        return aFav ? -1 : 1;
                    }
                    return a.getName().toLowerCase(Locale.US)
                            .compareTo(b.getName().toLowerCase(Locale.US));
                });
                break;
            case SORT_DEFAULT:
            default:
                break;
        }
        return sorted;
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
        String[] tokens = normalizedQuery.isEmpty()
                ? new String[0]
                : normalizedQuery.split("\\s+");

        for (Personality p : source) {
            boolean matchesCategory = CATEGORY_ALL.equalsIgnoreCase(normalizedCategory)
                    || p.getCategory().equalsIgnoreCase(normalizedCategory);
            if (!matchesCategory) {
                continue;
            }
            if (tokens.length == 0 || matchesAllTokens(p, tokens)) {
                filtered.add(p);
            }
        }
        return filtered;
    }

    private static boolean matchesAllTokens(Personality p, String[] tokens) {
        String searchable = (p.getName() + " "
                + p.getCategory() + " "
                + p.getRole() + " "
                + p.getEra() + " "
                + p.getSummary() + " "
                + p.getHistoricalImportance()).toLowerCase(Locale.US);
        for (String token : tokens) {
            if (!searchable.contains(token)) {
                return false;
            }
        }
        return true;
    }

    private static List<Personality> buildPersonalities() {
        List<Personality> list = new ArrayList<>();

        // Indian Leaders
        list.add(new Personality(
                "apj_kalam",
                "A. P. J. Abdul Kalam",
                "Aerospace Scientist & President",
                "1931 – 2015",
                CATEGORY_INDIAN_LEADERS,
                "15 October 1931",
                "27 July 2015",
                "Known as the People's President, inspiring millions through science, humility, and education.",
                "Played a pivotal role in India's civilian space program and missile development as the 'Missile Man of India,' and later used the presidency to inspire youth toward scientific innovation and national vision.",
                "Dream, dream, dream. Dreams transform into thoughts and thoughts result in action.",
                "AK",
                R.color.persona_primary,
                R.drawable.portrait_apj_kalam
        ));
        list.add(new Personality(
                "shivaji_maharaj",
                "Chhatrapati Shivaji Maharaj",
                "Founder of the Maratha Empire",
                "1630 – 1680",
                CATEGORY_INDIAN_LEADERS,
                "19 February 1630",
                "3 April 1680",
                "Pioneered naval strategy, administrative reforms, and resilient statecraft in 17th-century India.",
                "Established an efficient, inclusive civil administration and fortified naval defense along the western coast, laying the foundations of the Maratha Empire and inspiring generations with disciplined leadership.",
                "Never bend your head; always hold it high.",
                "SM",
                R.color.persona_primary,
                R.drawable.portrait_shivaji_maharaj
        ));
        list.add(new Personality(
                "ashoka",
                "Emperor Ashoka",
                "Mauryan Emperor",
                "c. 304 – 232 BCE",
                CATEGORY_INDIAN_LEADERS,
                "c. 304 BCE",
                "c. 232 BCE",
                "Embraced compassion, public welfare, and ethical governance inscribed across stone edicts.",
                "Transformed imperial governance after the Kalinga War by promoting Dhamma, nonviolence, religious tolerance, hospitals, and public highways documented across India's oldest deciphered stone inscriptions.",
                "Peace and kindness endure far longer than conquest.",
                "EA",
                R.color.persona_primary,
                R.drawable.portrait_ashoka
        ));

        // Freedom Fighters
        list.add(new Personality(
                "mahatma_gandhi",
                "Mahatma Gandhi",
                "Leader of Nonviolent Resistance",
                "1869 – 1948",
                CATEGORY_FREEDOM_FIGHTERS,
                "2 October 1869",
                "30 January 1948",
                "Guided India's independence movement through Satyagraha, truth, and peaceful civil resistance.",
                "Shaped modern global activism by demonstrating how organized nonviolent protest could challenge colonial rule, inspiring civil rights movements led by figures such as Martin Luther King Jr. and Nelson Mandela.",
                "Be the change that you wish to see in the world.",
                "MG",
                R.color.persona_secondary,
                R.drawable.portrait_mahatma_gandhi
        ));
        list.add(new Personality(
                "rani_lakshmibai",
                "Rani Lakshmibai",
                "Queen of Jhansi",
                "1828 – 1858",
                CATEGORY_FREEDOM_FIGHTERS,
                "19 November 1828",
                "18 June 1858",
                "Led Jhansi with fearless courage and became an enduring symbol of resistance and liberty.",
                "Emerges as one of the defining figures of the 1857 uprising, shattering gender expectations on the battlefield and inspiring Indian patriotism, literature, and women's leadership for generations.",
                "We fight for independence, with honor guiding every step.",
                "RL",
                R.color.persona_secondary,
                R.drawable.portrait_rani_lakshmibai
        ));
        list.add(new Personality(
                "subhas_bose",
                "Subhas Chandra Bose",
                "Revolutionary & INA Leader",
                "1897 – 1945",
                CATEGORY_FREEDOM_FIGHTERS,
                "23 January 1897",
                "18 August 1945",
                "Mobilized the Indian National Army and stirred generations with calls for complete independence.",
                "Energized the push for Purna Swaraj (complete independence) through bold international diplomacy and the formation of the Azad Hind Fauj, leaving a lasting mark on India's national consciousness.",
                "Freedom is not given, it is taken.",
                "SB",
                R.color.persona_secondary,
                R.drawable.portrait_subhas_bose
        ));

        // Scientists
        list.add(new Personality(
                "cv_raman",
                "C. V. Raman",
                "Nobel Laureate Physicist",
                "1888 – 1970",
                CATEGORY_SCIENTISTS,
                "7 November 1888",
                "21 November 1970",
                "Discovered the Raman Effect on light scattering, earning Asia's first Nobel Prize in Science.",
                "His discovery revolutionized molecular spectroscopy across chemistry, medicine, and materials science. India celebrates National Science Day each year on February 28 to honor the Raman Effect.",
                "Ask the right questions, and nature will open the doors to her secrets.",
                "CR",
                R.color.persona_tertiary,
                R.drawable.portrait_cv_raman
        ));
        list.add(new Personality(
                "ada_lovelace",
                "Ada Lovelace",
                "Mathematician & Pioneer",
                "1815 – 1852",
                CATEGORY_SCIENTISTS,
                "10 December 1815",
                "27 November 1852",
                "Wrote the first published algorithm intended for Charles Babbage's Analytical Engine.",
                "Recognized as the world's first computer programmer, she foresaw that computing machines could manipulate symbols, music, and logic—far beyond mere arithmetic calculation.",
                "That brain of mine is something more than merely mortal; as time will show.",
                "AL",
                R.color.persona_tertiary,
                R.drawable.portrait_ada_lovelace
        ));
        list.add(new Personality(
                "marie_curie",
                "Marie Curie",
                "Physicist & Chemist",
                "1867 – 1934",
                CATEGORY_SCIENTISTS,
                "7 November 1867",
                "4 July 1934",
                "First person to win two Nobel Prizes across distinct scientific disciplines.",
                "Pioneered radioactivity research, discovered polonium and radium, and brought mobile X-ray units to wartime field hospitals—transforming modern nuclear physics and cancer therapy.",
                "Nothing in life is to be feared, it is only to be understood.",
                "MC",
                R.color.persona_tertiary,
                R.drawable.portrait_marie_curie
        ));

        // Writers
        list.add(new Personality(
                "thiruvalluvar",
                "Thiruvalluvar",
                "Classical Tamil Poet",
                "c. 1st–5th Century CE",
                CATEGORY_WRITERS,
                "c. 1st Century BCE",
                "Date unknown",
                "Author of the Thirukkural, a timeless treatise on virtue, governance, and human love.",
                "Composed 1,330 concise couplets offering universal guidance on ethics, leadership, friendship, and justice. Translated into dozens of languages, the Thirukkural remains a cornerstone of Tamil and world literature.",
                "Wealth of knowledge is the greatest wealth; all else fades away.",
                "TV",
                R.color.persona_secondary,
                R.drawable.portrait_thiruvalluvar
        ));
        list.add(new Personality(
                "rabindranath_tagore",
                "Rabindranath Tagore",
                "Poet, Novelist & Polymath",
                "1861 – 1941",
                CATEGORY_WRITERS,
                "7 May 1861",
                "7 August 1941",
                "First non-European Nobel laureate in Literature, author of Gitanjali and celebrated educator.",
                "Modernized Bengali literature, composed the national anthems of both India and Bangladesh, and founded Visva-Bharati University to champion creative, nature-centered learning.",
                "You can't cross the sea merely by standing and staring at the water.",
                "RT",
                R.color.persona_secondary,
                R.drawable.portrait_rabindranath_tagore
        ));
        list.add(new Personality(
                "william_shakespeare",
                "William Shakespeare",
                "Playwright & Poet",
                "1564 – 1616",
                CATEGORY_WRITERS,
                "26 April 1564 (baptized)",
                "23 April 1616",
                "Renowned dramatist whose plays and sonnets profoundly shaped world literature and language.",
                "Introduced over a thousand enduring words and idioms to English while crafting tragedies, comedies, and histories that continue to be performed and studied worldwide four centuries later.",
                "We know what we are, but know not what we may be.",
                "WS",
                R.color.persona_secondary,
                R.drawable.portrait_william_shakespeare
        ));

        // Social Reformers
        list.add(new Personality(
                "savitribai_phule",
                "Savitribai Phule",
                "Educator & Reformer",
                "1831 – 1897",
                CATEGORY_SOCIAL_REFORMERS,
                "3 January 1831",
                "10 March 1897",
                "Founded India's first girls' school in Pune and championed women's education and dignity.",
                "Regarded as the pioneer of modern Indian feminism and girls' education, she defied intense social opposition to open schools for girls and marginalized communities and fought caste and gender discrimination.",
                "Go, get education; be self-reliant and work.",
                "SP",
                R.color.persona_primary,
                R.drawable.portrait_savitribai_phule
        ));
        list.add(new Personality(
                "br_ambedkar",
                "Dr. B. R. Ambedkar",
                "Jurist & Constitutional Architect",
                "1891 – 1956",
                CATEGORY_SOCIAL_REFORMERS,
                "14 April 1891",
                "6 December 1956",
                "Principal architect of the Indian Constitution who fought tirelessly for justice and equality.",
                "Chaired the Drafting Committee of India's Constitution, embedding fundamental rights, equality before the law, and social protections that continue to anchor the world's largest democracy.",
                "Cultivation of mind should be the ultimate aim of human existence.",
                "BA",
                R.color.persona_primary,
                R.drawable.portrait_br_ambedkar
        ));
        list.add(new Personality(
                "ram_mohan_roy",
                "Raja Ram Mohan Roy",
                "Reformist & Scholar",
                "1772 – 1833",
                CATEGORY_SOCIAL_REFORMERS,
                "22 May 1772",
                "27 September 1833",
                "Pioneered modern education, press freedom, and vital social reforms in 19th-century Bengal.",
                "Often called the 'Father of the Indian Renaissance,' he successfully campaigned for the abolition of Sati, supported women's property rights, and helped usher in scientific and rational education.",
                "Truth and reason illuminate the path toward a just society.",
                "RR",
                R.color.persona_primary,
                R.drawable.portrait_ram_mohan_roy
        ));

        // World Leaders
        list.add(new Personality(
                "nelson_mandela",
                "Nelson Mandela",
                "Anti-Apartheid Leader & President",
                "1918 – 2013",
                CATEGORY_WORLD_LEADERS,
                "18 July 1918",
                "5 December 2013",
                "Champion of reconciliation and democracy who became South Africa's first Black president.",
                "After 27 years of imprisonment, he guided South Africa's peaceful transition away from apartheid through truth, forgiveness, and inclusive democratic leadership, earning the 1993 Nobel Peace Prize.",
                "It always seems impossible until it's done.",
                "NM",
                R.color.persona_tertiary,
                R.drawable.portrait_nelson_mandela
        ));
        list.add(new Personality(
                "abraham_lincoln",
                "Abraham Lincoln",
                "16th U.S. President",
                "1809 – 1865",
                CATEGORY_WORLD_LEADERS,
                "12 February 1809",
                "15 April 1865",
                "Preserved unity and helped end slavery through steady resolve and principled leadership.",
                "Led the United States through the Civil War, issued the Emancipation Proclamation, and championed the 13th Amendment abolishing slavery—forever reshaping modern democratic ideals.",
                "In the end, it's not the years in your life that count. It's the life in your years.",
                "AL",
                R.color.persona_tertiary,
                R.drawable.portrait_abraham_lincoln
        ));
        list.add(new Personality(
                "elizabeth_i",
                "Queen Elizabeth I",
                "Monarch of England",
                "1533 – 1603",
                CATEGORY_WORLD_LEADERS,
                "7 September 1533",
                "24 March 1603",
                "Guided the Elizabethan era, fostering cultural flourishing, literature, and maritime exploration.",
                "Her 44-year reign brought relative political stability, witnessed the golden age of English drama led by Shakespeare, and transformed England into a major maritime and cultural power.",
                "I have already joined myself in marriage to a husband, namely the kingdom of England.",
                "QE",
                R.color.persona_tertiary,
                R.drawable.portrait_elizabeth_i
        ));

        return list;
    }

    private static List<LearningModule> buildLearningModules() {
        List<LearningModule> list = new ArrayList<>();
        list.add(new LearningModule(
                "mod_indian_leadership",
                "Pillars of Indian Leadership",
                "Indian Leaders",
                "8 min read",
                "Trace governance and vision from Emperor Ashoka to A. P. J. Abdul Kalam.",
                R.drawable.ic_hourglass
        ));
        list.add(new LearningModule(
                "mod_freedom_struggle",
                "Voices of Independence",
                "Freedom Fighters",
                "10 min read",
                "Explore courage and sacrifice through Mahatma Gandhi, Rani Lakshmibai, and Netaji.",
                R.drawable.ic_bookmark
        ));
        list.add(new LearningModule(
                "mod_scientific_breakthroughs",
                "Minds of Discovery",
                "Scientists",
                "7 min read",
                "Follow C. V. Raman, Ada Lovelace, and Marie Curie across physics and computing.",
                R.drawable.ic_compass
        ));
        list.add(new LearningModule(
                "mod_reformers_and_writers",
                "Pens That Changed Society",
                "Writers & Reformers",
                "9 min read",
                "Learn how Thiruvalluvar, Tagore, and Savitribai Phule transformed culture and education.",
                R.drawable.ic_quill
        ));
        return list;
    }
}
