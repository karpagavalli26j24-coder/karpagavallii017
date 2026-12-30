package com.example.persona;

import com.example.persona.database.ArchiveStore;
import com.example.persona.models.Personality;

import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class ArchiveFilterTest {

    private List<Personality> sample;

    @Before
    public void setUp() {
        sample = Arrays.asList(
                new Personality(
                        "ada", "Ada Lovelace", "Mathematician", "1815 - 1852",
                        ArchiveStore.CATEGORY_SCIENTISTS, "First algorithm pioneer.",
                        "Quote", "AL", 0, 0
                ),
                new Personality(
                        "tagore", "Rabindranath Tagore", "Poet", "1861 - 1941",
                        ArchiveStore.CATEGORY_WRITERS, "Nobel laureate in literature.",
                        "Quote", "RT", 0, 0
                ),
                new Personality(
                        "kalam", "A. P. J. Abdul Kalam", "President", "1931 - 2015",
                        ArchiveStore.CATEGORY_INDIAN_LEADERS, "Aerospace scientist and leader.",
                        "Quote", "AK", 0, 0
                ),
                new Personality(
                        "gandhi", "Mahatma Gandhi", "Freedom Leader", "1869 - 1948",
                        ArchiveStore.CATEGORY_FREEDOM_FIGHTERS, "Led nonviolent independence movement.",
                        "Quote", "MG", 0, 0
                ),
                new Personality(
                        "phule", "Savitribai Phule", "Reformer", "1831 - 1897",
                        ArchiveStore.CATEGORY_SOCIAL_REFORMERS, "Champion of women's education.",
                        "Quote", "SP", 0, 0
                ),
                new Personality(
                        "mandela", "Nelson Mandela", "President", "1918 - 2013",
                        ArchiveStore.CATEGORY_WORLD_LEADERS, "Anti-apartheid leader and statesman.",
                        "Quote", "NM", 0, 0
                )
        );
    }

    @Test
    public void filterAll_withEmptyQuery_returnsAll() {
        List<Personality> result = ArchiveStore.filterPersonalities(
                sample, ArchiveStore.CATEGORY_ALL, ""
        );
        assertEquals(6, result.size());
    }

    @Test
    public void filterByCategory_returnsMatchingOnly() {
        List<Personality> writers = ArchiveStore.filterPersonalities(
                sample, ArchiveStore.CATEGORY_WRITERS, ""
        );
        assertEquals(1, writers.size());
        assertEquals("tagore", writers.get(0).getId());

        List<Personality> reformers = ArchiveStore.filterPersonalities(
                sample, ArchiveStore.CATEGORY_SOCIAL_REFORMERS, ""
        );
        assertEquals(1, reformers.size());
        assertEquals("phule", reformers.get(0).getId());
    }

    @Test
    public void filterBySearchQuery_matchesNameAndSummaryCaseInsensitive() {
        List<Personality> byName = ArchiveStore.filterPersonalities(
                sample, ArchiveStore.CATEGORY_ALL, "LOVELACE"
        );
        assertEquals(1, byName.size());
        assertEquals("ada", byName.get(0).getId());

        List<Personality> bySummary = ArchiveStore.filterPersonalities(
                sample, ArchiveStore.CATEGORY_ALL, "aerospace"
        );
        assertEquals(1, bySummary.size());
        assertEquals("kalam", bySummary.get(0).getId());
    }

    @Test
    public void filterByCategoryAndQuery_intersectsResults() {
        List<Personality> result = ArchiveStore.filterPersonalities(
                sample, ArchiveStore.CATEGORY_SCIENTISTS, "nonviolent"
        );
        assertEquals(0, result.size());
    }

    @Test
    public void countByCategory_returnsAccurateCounts() {
        assertEquals(6, ArchiveStore.countByCategory(sample, ArchiveStore.CATEGORY_ALL));
        assertEquals(1, ArchiveStore.countByCategory(sample, ArchiveStore.CATEGORY_INDIAN_LEADERS));
        assertEquals(1, ArchiveStore.countByCategory(sample, ArchiveStore.CATEGORY_FREEDOM_FIGHTERS));
        assertEquals(1, ArchiveStore.countByCategory(sample, ArchiveStore.CATEGORY_SCIENTISTS));
        assertEquals(1, ArchiveStore.countByCategory(sample, ArchiveStore.CATEGORY_WRITERS));
        assertEquals(1, ArchiveStore.countByCategory(sample, ArchiveStore.CATEGORY_SOCIAL_REFORMERS));
        assertEquals(1, ArchiveStore.countByCategory(sample, ArchiveStore.CATEGORY_WORLD_LEADERS));
    }
}
