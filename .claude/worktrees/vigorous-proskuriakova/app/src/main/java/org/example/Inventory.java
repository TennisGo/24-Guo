package org.example;

import java.util.ArrayList;
import java.util.List;

public class Inventory {

    private List<Guitar> guitars;

    public Inventory() {
        guitars = new ArrayList<>();
    }

    public void addGuitar(String serialNumber, double price, Builder builder,
                          String model, Type type, Wood backWood, Wood topWood) {
        Guitar guitar = new Guitar(serialNumber, price, builder, model, type, backWood, topWood);
        guitars.add(guitar);
    }

    public Guitar getGuitar(String serialNumber) {
        for (Guitar guitar : guitars) {
            if (guitar.getSerialNumber().equals(serialNumber)) {
                return guitar;
            }
        }
        return null;
    }

    public Guitar search(Guitar searchGuitar) {
        for (Guitar guitar : guitars) {

            if (searchGuitar.getBuilder() != null &&
                    searchGuitar.getBuilder() != guitar.getBuilder()) {
                continue;
            }

            if (searchGuitar.getModel() != null &&
                    !searchGuitar.getModel().isEmpty() &&
                    !searchGuitar.getModel().equalsIgnoreCase(guitar.getModel())) {
                continue;
            }

            if (searchGuitar.getType() != null &&
                    searchGuitar.getType() != guitar.getType()) {
                continue;
            }

            if (searchGuitar.getBackWood() != null &&
                    searchGuitar.getBackWood() != guitar.getBackWood()) {
                continue;
            }

            if (searchGuitar.getTopWood() != null &&
                    searchGuitar.getTopWood() != guitar.getTopWood()) {
                continue;
            }

            return guitar;
        }
        return null;
    }

    public List<Guitar> getAllGuitars() {
        return guitars;
    }

    // ---------------------------------------------------------------
    // Use Case: Find All Matching Guitars
    // ---------------------------------------------------------------
    // TODO (Students): Implement this method.
    //
    // Goal: Return ALL guitars that match the given search criteria,
    //       not just the first one.
    //
    // Collection choice:  Why List<Guitar> (ArrayList)?
    //   - Results must preserve insertion order for display.
    //   - Multiple guitars can share identical specs (different serials),
    //     so a Set would wrongly deduplicate them.
    //   - A Map is wrong here: we are returning results, not mapping keys.
    //   Conclusion: List<Guitar> is the correct abstraction.
    //
    // Matching rules (same as search()):
    //   - If a field on searchGuitar is null (or empty for model),
    //     treat it as a wildcard — it matches any value.
    //   - All non-null fields must match.
    //
    // Main Flow:
    //   1. Create an empty List<Guitar> to hold results.
    //   2. Iterate over every guitar in the inventory.
    //   3. For each guitar, check all non-null criteria from searchGuitar.
    //   4. If the guitar passes all criteria, add it to the results list.
    //   5. Return the results list.
    //
    // Alternate Flow A — no match:
    //   If no guitar passes the criteria, return an empty (non-null) list.
    //
    // Alternate Flow B — all criteria null:
    //   If every field on searchGuitar is null/empty, every guitar passes,
    //   so the returned list contains all guitars in the inventory.
    // ---------------------------------------------------------------
    public List<Guitar> searchAll(Guitar searchGuitar) {
        // TODO: implement
        return null;
    }
}