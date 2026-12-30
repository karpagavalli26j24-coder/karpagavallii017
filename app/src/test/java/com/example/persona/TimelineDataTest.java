package com.example.persona;

import com.example.persona.database.TimelineData;
import com.example.persona.models.TimelineEvent;

import org.junit.Test;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class TimelineDataTest {

    @Test
    public void allEighteenTimelines_haveAtLeastFourCompleteEvents() {
        Map<String, List<TimelineEvent>> all = TimelineData.getAll();
        assertEquals(18, all.size());

        for (Map.Entry<String, List<TimelineEvent>> entry : all.entrySet()) {
            List<TimelineEvent> events = entry.getValue();
            assertTrue("Expected >= 4 events for " + entry.getKey(), events.size() >= 4);
            for (TimelineEvent event : events) {
                assertFalse("Empty year for " + entry.getKey(), event.getYear().trim().isEmpty());
                assertFalse("Empty title for " + entry.getKey(), event.getTitle().trim().isEmpty());
                assertFalse("Empty desc for " + entry.getKey(), event.getDescription().trim().isEmpty());
            }
        }
    }

    @Test
    public void getById_returnsEventsOrEmptyList() {
        assertFalse(TimelineData.getById("apj_kalam").isEmpty());
        assertFalse(TimelineData.getById("marie_curie").isEmpty());
        assertTrue(TimelineData.getById("unknown").isEmpty());
        assertTrue(TimelineData.getById(null).isEmpty());
    }
}
