package com.example.persona;

import com.example.persona.database.ArchiveStore;
import com.example.persona.models.Personality;

import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.Assert.assertEquals;

public class FilterSortTest {

    private List<Personality> dataset;

    @Before
    public void setUp() {
        dataset = Arrays.asList(
                new Personality(
                        "tagore", "Rabindranath Tagore", "Poet", "1861 – 1941",
                        ArchiveStore.CATEGORY_WRITERS, "7 May 1861", "7 August 1941",
                        "Nobel laureate.", "Modernized Bengali literature.",
                        "Quote", "RT", 0, 0
                ),
                new Personality(
                        "ada", "Ada Lovelace", "Mathematician", "1815 – 1852",
                        ArchiveStore.CATEGORY_SCIENTISTS, "10 December 1815", "27 November 1852",
                        "First programmer.", "Wrote first algorithm.",
                        "Quote", "AL", 0, 0
                ),
                new Personality(
                        "mandela", "Nelson Mandela", "President", "1918 – 2013",
                        ArchiveStore.CATEGORY_WORLD_LEADERS, "18 July 1918", "5 December 2013",
                        "Anti-apartheid leader.", "Champion of reconciliation.",
                        "Quote", "NM", 0, 0
                ),
                new Personality(
                        "curie", "Marie Curie", "Physicist", "1867 – 1934",
                        ArchiveStore.CATEGORY_SCIENTISTS, "7 November 1867", "4 July 1934",
                        "Radioactivity pioneer.", "Two Nobel Prizes.",
                        "Quote", "MC", 0, 0
                )
        );
    }

    @Test
    public void sortNameAsc_ordersAlphabetically() {
        List<Personality> res = ArchiveStore.sortPersonalities(
                dataset, ArchiveStore.SORT_NAME_ASC, Collections.emptySet()
        );
        assertEquals("ada", res.get(0).getId());
        assertEquals("curie", res.get(1).getId());
        assertEquals("mandela", res.get(2).getId());
        assertEquals("tagore", res.get(3).getId());
    }

    @Test
    public void sortNameDesc_ordersReverseAlphabetically() {
        List<Personality> res = ArchiveStore.sortPersonalities(
                dataset, ArchiveStore.SORT_NAME_DESC, Collections.emptySet()
        );
        assertEquals("tagore", res.get(0).getId());
        assertEquals("mandela", res.get(1).getId());
        assertEquals("curie", res.get(2).getId());
        assertEquals("ada", res.get(3).getId());
    }

    @Test
    public void sortByCategory_groupsAndOrdersByName() {
        List<Personality> res = ArchiveStore.sortPersonalities(
                dataset, ArchiveStore.SORT_CATEGORY, Collections.emptySet()
        );
        assertEquals("ada", res.get(0).getId());
        assertEquals("curie", res.get(1).getId());
        assertEquals("mandela", res.get(2).getId());
        assertEquals("tagore", res.get(3).getId());
    }

    @Test
    public void sortFavoritesFirst_placesSavedItemsAtTop() {
        Set<String> favs = new HashSet<>(Arrays.asList("tagore", "curie"));
        List<Personality> res = ArchiveStore.sortPersonalities(
                dataset, ArchiveStore.SORT_FAVORITES_FIRST, favs
        );
        assertEquals("curie", res.get(0).getId());
        assertEquals("tagore", res.get(1).getId());
        assertEquals("ada", res.get(2).getId());
        assertEquals("mandela", res.get(3).getId());
    }

    @Test
    public void filterAndSortCombined_filtersThenSorts() {
        List<Personality> filtered = ArchiveStore.filterPersonalities(
                dataset, ArchiveStore.CATEGORY_SCIENTISTS, ""
        );
        List<Personality> sorted = ArchiveStore.sortPersonalities(
                filtered, ArchiveStore.SORT_NAME_DESC, Collections.emptySet()
        );
        assertEquals(2, sorted.size());
        assertEquals("curie", sorted.get(0).getId());
        assertEquals("ada", sorted.get(1).getId());
    }
}
