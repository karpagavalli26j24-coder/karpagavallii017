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
                        ArchiveStore.CATEGORY_SCIENTISTS, "10 December 1815", "27 November 1852",
                        "First algorithm pioneer.",
                        "Recognized as the world's first computer programmer.",
                        "Quote", "AL", 0, 0
                ),
                new Personality(
                        "tagore", "Rabindranath Tagore", "Poet", "1861 - 1941",
                        ArchiveStore.CATEGORY_WRITERS, "7 May 1861", "7 August 1941",
                        "Nobel laureate in literature.",
                        "First non-European Nobel laureate in Literature.",
                        "Quote", "RT", 0, 0
                ),
                new Personality(
                        "kalam", "A. P. J. Abdul Kalam", "President", "1931 - 2015",
                        ArchiveStore.CATEGORY_INDIAN_LEADERS, "15 October 1931", "27 July 2015",
                        "Aerospace scientist and leader.",
                        "Inspired generations toward space science and education.",
                        "Quote", "AK", 0, 0
                ),
                new Personality(
                        "gandhi", "Mahatma Gandhi", "Freedom Leader", "1869 - 1948",
                        ArchiveStore.CATEGORY_FREEDOM_FIGHTERS, "2 October 1869", "30 January 1948",
                        "Led nonviolent independence movement.",
                        "Shaped modern nonviolent civil resistance globally.",
                        "Quote", "MG", 0, 0
                ),
                new Personality(
                        "phule", "Savitribai Phule", "Reformer", "1831 - 1897",
                        ArchiveStore.CATEGORY_SOCIAL_REFORMERS, "3 January 1831", "10 March 1897",
                        "Champion of women's education.",
                        "Founded India's first girls' school in Pune.",
                        "Quote", "SP", 0, 0
                ),
                new Personality(
                        "mandela", "Nelson Mandela", "President", "1918 - 2013",
                        ArchiveStore.CATEGORY_WORLD_LEADERS, "18 July 1918", "5 December 2013",
                        "Anti-apartheid leader and statesman.",
                        "Guided South Africa's peaceful transition to democracy.",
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
    public void filterBySearchQuery_matchesNameSummaryAndImportance() {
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

        List<Personality> byImportance = ArchiveStore.filterPersonalities(
                sample, ArchiveStore.CATEGORY_ALL, "democracy"
        );
        assertEquals(1, byImportance.size());
        assertEquals("mandela", byImportance.get(0).getId());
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
