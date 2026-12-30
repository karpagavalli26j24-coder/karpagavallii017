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
                        "Quote", "AL", 0
                ),
                new Personality(
                        "leo", "Leonardo da Vinci", "Polymath", "1452 - 1519",
                        ArchiveStore.CATEGORY_ARTISTS, "Renaissance painter and inventor.",
                        "Quote", "LD", 0
                ),
                new Personality(
                        "kalam", "A. P. J. Abdul Kalam", "President", "1931 - 2015",
                        ArchiveStore.CATEGORY_LEADERS, "Aerospace scientist and leader.",
                        "Quote", "AK", 0
                )
        );
    }

    @Test
    public void filterAll_withEmptyQuery_returnsAll() {
        List<Personality> result = ArchiveStore.filterPersonalities(
                sample, ArchiveStore.CATEGORY_ALL, ""
        );
        assertEquals(3, result.size());
    }

    @Test
    public void filterByCategory_returnsMatchingOnly() {
        List<Personality> result = ArchiveStore.filterPersonalities(
                sample, ArchiveStore.CATEGORY_ARTISTS, ""
        );
        assertEquals(1, result.size());
        assertEquals("leo", result.get(0).getId());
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
                sample, ArchiveStore.CATEGORY_SCIENTISTS, "painter"
        );
        assertEquals(0, result.size());
    }

    @Test
    public void countByCategory_returnsAccurateCounts() {
        assertEquals(3, ArchiveStore.countByCategory(sample, ArchiveStore.CATEGORY_ALL));
        assertEquals(1, ArchiveStore.countByCategory(sample, ArchiveStore.CATEGORY_LEADERS));
        assertEquals(0, ArchiveStore.countByCategory(sample, ArchiveStore.CATEGORY_SCHOLARS));
    }
}
