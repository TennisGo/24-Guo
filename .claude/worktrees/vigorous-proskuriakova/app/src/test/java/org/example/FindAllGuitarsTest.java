package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

/**
 * Use Case: Find All Matching Guitars
 * ====================================
 * Actor:        Customer
 * Goal:         Find every guitar in the inventory that matches
 *               a set of optional search criteria.
 * Precondition: The inventory has been loaded with at least one guitar.
 *
 * Main Flow:
 *   1. Customer provides one or more search criteria
 *      (builder, model, type, backWood, topWood — all optional).
 *   2. System searches the entire inventory.
 *   3. System collects ALL guitars that satisfy every provided criterion.
 *   4. System returns the list of matching guitars.
 *
 * Alternate Flow A — No match found:
 *   3a. No guitar satisfies all criteria.
 *   4a. System returns an empty list (not null).
 *
 * Alternate Flow B — All criteria are empty/null:
 *   2b. No criterion is specified (all null or empty string).
 *   3b. Every guitar in the inventory passes.
 *   4b. System returns a list containing every guitar.
 *
 * Collection Design Rationale
 * ---------------------------
 * We use List<Guitar> (specifically ArrayList) because:
 *   - Results should be returned in insertion order for consistent display.
 *   - Two guitars may have identical specs but different serial numbers;
 *     a Set would incorrectly merge them (requires equals/hashCode override).
 *   - A Map is for key-to-value lookup, not for returning variable-length
 *     search results.
 * ====================================
 *
 * STUDENT EXERCISE
 * ----------------
 * Step 1 (Tests):  Fill in each test body below.
 *                  Run the tests — they should FAIL because searchAll()
 *                  is not implemented yet. That is expected (Red phase).
 *
 * Step 2 (Implement): Open Inventory.java and implement searchAll().
 *                     Re-run the tests until they all pass (Green phase).
 */
public class FindAllGuitarsTest {

    private Inventory inventory;

    @BeforeEach
    void setUp() {
        inventory = new Inventory();
        // Inventory contains 4 guitars for all tests
        inventory.addGuitar("SN001", 1500.0, Builder.FENDER, "Stratocaster", Type.ELECTRIC,  Wood.MAPLE,    Wood.MAPLE);
        inventory.addGuitar("SN002", 1800.0, Builder.FENDER, "Telecaster",   Type.ELECTRIC,  Wood.MAPLE,    Wood.ROSEWOOD);
        inventory.addGuitar("SN003", 2500.0, Builder.MARTIN, "D-28",         Type.ACOUSTIC,  Wood.ROSEWOOD, Wood.ROSEWOOD);
        inventory.addGuitar("SN004", 1200.0, Builder.MARTIN, "000-15",       Type.ACOUSTIC,  Wood.MAPLE,    Wood.MAPLE);
    }

    // ------------------------------------------------------------------
    // Main Flow: criteria match more than one guitar
    // ------------------------------------------------------------------
    @Test
    void testSearchAll_multipleMatches() {
        // TODO: Create a Guitar search template where builder = Builder.FENDER
        //       and all other fields are null.
        //       (Hint: new Guitar(null, 0.0, Builder.FENDER, null, null, null, null))

        // TODO: Call inventory.searchAll() with the template.

        // TODO: Assert the result list is not null.

        // TODO: Assert the result list contains exactly 2 guitars (SN001, SN002).

        // TODO: Assert every guitar in the result has builder == Builder.FENDER.
    }

    // ------------------------------------------------------------------
    // Alternate Flow A: no guitar matches the criteria
    // ------------------------------------------------------------------
    @Test
    void testSearchAll_noMatches() {
        // In setUp there is no MARTIN + ELECTRIC guitar, so use that combo.
        // TODO: Create a search template: builder = Builder.MARTIN, type = Type.ELECTRIC,
        //       all other fields null.

        // TODO: Call inventory.searchAll() with the template.

        // TODO: Assert the result is not null.

        // TODO: Assert the result list is empty (size == 0).
    }

    // ------------------------------------------------------------------
    // Alternate Flow B: all criteria are null — return entire inventory
    // ------------------------------------------------------------------
    @Test
    void testSearchAll_allCriteriaNull() {
        // TODO: Create a search template with every field null/empty:
        //       new Guitar(null, 0.0, null, null, null, null, null)

        // TODO: Call inventory.searchAll() with the template.

        // TODO: Assert the result contains all 4 guitars from setUp.
    }

    // ------------------------------------------------------------------
    // Bonus: criteria narrow results to exactly one guitar
    // ------------------------------------------------------------------
    @Test
    void testSearchAll_exactlyOneMatch() {
        // SN003 is the only guitar with builder=MARTIN, type=ACOUSTIC,
        // backWood=ROSEWOOD, and topWood=ROSEWOOD.
        // TODO: Build a matching template and verify only SN003 is returned.
    }
}
