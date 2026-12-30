package com.example.persona;

import com.example.persona.database.BiographyData;
import com.example.persona.models.Biography;

import org.junit.Test;

import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

public class BiographyDataTest {

    @Test
    public void allEighteenBiographies_areCompleteAndNonEmpty() {
        Map<String, Biography> all = BiographyData.getAll();
        assertEquals(18, all.size());

        for (Map.Entry<String, Biography> entry : all.entrySet()) {
            Biography bio = entry.getValue();
            assertNotNull("Missing biography for " + entry.getKey(), bio);
            assertFalse("Empty earlyLife for " + entry.getKey(), bio.getEarlyLife().trim().isEmpty());
            assertFalse("Empty education for " + entry.getKey(), bio.getEducation().trim().isEmpty());
            assertFalse("Empty achievements for " + entry.getKey(), bio.getAchievements().trim().isEmpty());
            assertFalse("Empty contributions for " + entry.getKey(), bio.getContributions().trim().isEmpty());
            assertFalse("Empty historicalImportance for " + entry.getKey(),
                    bio.getHistoricalImportance().trim().isEmpty());
        }
    }

    @Test
    public void getById_returnsMatchOrNull() {
        assertNotNull(BiographyData.getById("apj_kalam"));
        assertNotNull(BiographyData.getById("thiruvalluvar"));
        assertNull(BiographyData.getById("unknown_id"));
        assertNull(BiographyData.getById(null));
    }
}
