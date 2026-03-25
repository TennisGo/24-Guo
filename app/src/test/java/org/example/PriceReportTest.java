package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PriceReportTest {

    private Inventory inventory;
    private PriceReport report;

    // Note: guitars are added out of price order on purpose.
    // This ensures the sort is actually tested, not just lucky ordering.
    @BeforeEach
    void setUp() {
        inventory = new Inventory();
        inventory.addGuitar("V9512",  1549.95, Builder.FENDER,
                "Stratocastor", GuitarType.ELECTRIC,  Wood.MAPLE,    Wood.MAPLE);
        inventory.addGuitar("V95693", 1499.95, Builder.FENDER,
                "Stratocastor", GuitarType.ELECTRIC,  Wood.MAPLE,    Wood.MAPLE);
        inventory.addGuitar("122784", 5495.95, Builder.MARTIN,
                "D-18",         GuitarType.ACOUSTIC,  Wood.ROSEWOOD, Wood.MAPLE);

        report = new PriceReport(inventory);
    }

    // The example report for setUp() is:
    /* 
    Price Report
    ------------
    $1499.95  FENDER Stratocastor (V95693)
    $1549.95  FENDER Stratocastor (V9512)
    $5495.95  MARTIN D-18 (122784)
    */

    // Main flow: generate() returns a non-null, non-empty string
    @Test
    void generate_shouldReturnNonEmptyReport() {
        String result = report.generate();

        assertNotNull(result);
        assertFalse(result.isEmpty());
    }

    // Main flow: report contains the header line
    @Test
    void generate_shouldContainHeader() {
        String result = report.generate();

        assertTrue(result.contains("Price Report"));
    }

    // Main flow: report lists guitars sorted by price, cheapest first
    // usage of String.indexOf(String str) :
    // - searches through a string from left to right and 
    // - returns the position (index) of the first character where str is found
    // - if str is not found, it returns -1
    @Test
    void generate_shouldListCheapestGuitarFirst() {
        String result = report.generate();

        int index1499 = result.indexOf("$1499.95");
        int index1549 = result.indexOf("$1549.95");
        int index5495 = result.indexOf("$5495.95");

        assertTrue(index1499 < index1549);
        assertTrue(index1549 < index5495);
    }

    // Main flow: every guitar's serial number appears in the report
    @Test
    void generate_shouldContainAllSerialNumbers() {
        String result = report.generate();

        assertTrue(result.contains("V95693"));
        assertTrue(result.contains("V9512"));
        assertTrue(result.contains("122784"));
    }

    // Main flow: every guitar's builder name appears in the report
    @Test
    void generate_shouldContainAllBuilders() {
        String result = report.generate();

        assertTrue(result.contains("FENDER"));
        assertTrue(result.contains("MARTIN"));
    }

    // Main flow: every guitar's model name appears in the report
    @Test
    void generate_shouldContainAllModels() {
        String result = report.generate();

        assertTrue(result.contains("Stratocastor"));
        assertTrue(result.contains("D-18"));
    }
}
