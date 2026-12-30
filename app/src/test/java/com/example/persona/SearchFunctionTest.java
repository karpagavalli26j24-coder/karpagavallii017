package com.example.persona;

import com.example.persona.database.ArchiveStore;
import com.example.persona.models.Personality;

import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class SearchFunctionTest {

    private List<Personality> dataset;

    @Before
    public void setUp() {
        dataset = Arrays.asList(
                new Personality(
                        "apj_kalam", "A. P. J. Abdul Kalam", "Aerospace Scientist & President",
                        "1931 – 2015", ArchiveStore.CATEGORY_INDIAN_LEADERS,
                        "15 October 1931", "27 July 2015",
                        "Missile Man of India.", "Inspired youth in space science.",
                        "Dream big.", "AK", 0, 0
                ),
                new Personality(
                        "cv_raman", "C. V. Raman", "Nobel Laureate Physicist",
                        "1888 – 1970", ArchiveStore.CATEGORY_SCIENTISTS,
                        "7 November 1888", "21 November 1970",
                        "Discovered Raman Effect.", "Asia's first Nobel Prize in science.",
                        "Ask right questions.", "CR", 0, 0
                ),
                new Personality(
                        "marie_curie", "Marie Curie", "Physicist & Chemist",
                        "1867 – 1934", ArchiveStore.CATEGORY_SCIENTISTS,
                        "7 November 1867", "4 July 1934",
                        "Radioactivity pioneer.", "Won two Nobel Prizes.",
                        "Nothing is to be feared.", "MC", 0, 0
                ),
                new Personality(
                        "mahatma_gandhi", "Mahatma Gandhi", "Freedom Leader",
                        "1869 – 1948", ArchiveStore.CATEGORY_FREEDOM_FIGHTERS,
                        "2 October 1869", "30 January 1948",
                        "Leader of nonviolent resistance.", "Guided India's independence.",
                        "Be the change.", "MG", 0, 0
                )
        );
    }

    @Test
    public void searchByName_isCaseInsensitiveAndPartial() {
        List<Personality> res = ArchiveStore.filterPersonalities(
                dataset, ArchiveStore.CATEGORY_ALL, "raman"
        );
        assertEquals(1, res.size());
        assertEquals("cv_raman", res.get(0).getId());
    }

    @Test
    public void searchByCategoryText_matchesCategoryName() {
        List<Personality> res = ArchiveStore.filterPersonalities(
                dataset, ArchiveStore.CATEGORY_ALL, "scientists"
        );
        assertEquals(2, res.size());

        List<Personality> freedom = ArchiveStore.filterPersonalities(
                dataset, ArchiveStore.CATEGORY_ALL, "freedom fighters"
        );
        assertEquals(1, freedom.size());
        assertEquals("mahatma_gandhi", freedom.get(0).getId());
    }

    @Test
    public void searchMultiToken_matchesAcrossNameAndCategory() {
        List<Personality> res = ArchiveStore.filterPersonalities(
                dataset, ArchiveStore.CATEGORY_ALL, "marie scientists"
        );
        assertEquals(1, res.size());
        assertEquals("marie_curie", res.get(0).getId());
    }

    @Test
    public void searchWithNullInputs_returnsAllSafely() {
        List<Personality> res = ArchiveStore.filterPersonalities(dataset, null, null);
        assertEquals(4, res.size());
    }
}
