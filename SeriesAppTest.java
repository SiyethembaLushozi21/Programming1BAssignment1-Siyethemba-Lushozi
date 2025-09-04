package com.mycompany.seriesapp.test;

import com.mycompany.seriesapp.Series;
import com.mycompany.seriesapp.SeriesModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SeriesAppTest {

    private Series seriesApp;

    @BeforeEach
    void setUp() {
        seriesApp = new Series();
        // Add a default series for testing
        SeriesModel defaultSeries = new SeriesModel("S001", "Test Series", 12, 10);
        seriesApp.addSeries(defaultSeries);
    }

    // Test 1: Search existing series
    @Test
    void TestSearchSeries() {
        SeriesModel result = seriesApp.searchSeries("S001");
        assertNotNull(result, "Series should be found");
        assertEquals("Test Series", result.seriesName);
        assertEquals(12, result.seriesAge);
        assertEquals(10, result.seriesNumberOfEpisodes);
    }

    // Test 2: Search series not found
    @Test
    void TestSearchSeries_SeriesNotFound() {
        SeriesModel result = seriesApp.searchSeries("S999");
        assertNull(result, "Series should not be found");
    }

    // Test 3: Update series
    @Test
    void TestUpdateSeries() {
        boolean updated = seriesApp.updateSeries("S001", "Updated Series", 15, 12);
        assertTrue(updated, "Series should be updated");

        SeriesModel result = seriesApp.searchSeries("S001");
        assertEquals("Updated Series", result.seriesName);
        assertEquals(15, result.seriesAge);
        assertEquals(12, result.seriesNumberOfEpisodes);
    }

    // Test 4: Delete series
    @Test
    void TestDeleteSeries() {
        boolean deleted = seriesApp.deleteSeries("S001");
        assertTrue(deleted, "Series should be deleted");

        SeriesModel result = seriesApp.searchSeries("S001");
        assertNull(result, "Series should no longer exist");
    }

    // Test 5: Delete series not found
    @Test
    void TestDeleteSeries_SeriesNotFound() {
        boolean deleted = seriesApp.deleteSeries("S999");
        assertFalse(deleted, "Series should not be deleted because it doesn't exist");
    }

    // Test 6: Valid series age
    @Test
    void TestSeriesAgeRestriction_AgeValid() {
        assertTrue(seriesApp.isAgeRestrictionValid(5), "Age 5 should be valid");
        assertTrue(seriesApp.isAgeRestrictionValid(2), "Age 2 should be valid");
        assertTrue(seriesApp.isAgeRestrictionValid(18), "Age 18 should be valid");
    }

    // Test 7: Invalid series age
    @Test
    void TestSeriesAgeRestriction_SeriesAgeInValid() {
        assertFalse(seriesApp.isAgeRestrictionValid(1), "Age 1 should be invalid");
        assertFalse(seriesApp.isAgeRestrictionValid(19), "Age 19 should be invalid");
        assertFalse(seriesApp.isAgeRestrictionValid(100), "Age 100 should be invalid");
    }
}
