package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class RemoveGuitarTest {

    private Inventory inventory;

    @BeforeEach
    void setUp() {
        inventory = new Inventory();
        inventory.addGuitar("V95693", 1499.95, Builder.FENDER,
                "Stratocastor", GuitarType.ELECTRIC, Wood.MAPLE, Wood.MAPLE);
        inventory.addGuitar("V9512", 1549.95, Builder.FENDER,
                "Stratocastor", GuitarType.ELECTRIC, Wood.MAPLE, Wood.MAPLE);
        inventory.addGuitar("122784", 5495.95, Builder.MARTIN,
                "D-18", GuitarType.ACOUSTIC, Wood.ROSEWOOD, Wood.MAPLE);
    }

    // Main flow: removed guitar is returned
    // Zach L.
    @Test
    void removeGuitar_shouldReturnTheRemovedGuitar() {
        // Arrange - completed with setUp() which will run before each test

        // TODO: Act: call inventory.removeGuitar("V95693") and store in a variable named result
        Guitar result = inventory.removeGuitar("V95693");

        // TODO: assert result is not null
        assertNotNull(result);
        

        // TODO: assert result's serial number equals "V95693"
        assertEquals("V95693", result.getSerialNumber());
    }

    // Main flow: guitar no longer exists in inventory after removal
    @Test
    void removeGuitar_shouldNoLongerBeFoundAfterRemoval() {
        // TODO: call inventory.removeGuitar("V95693")
        Guitar result = inventory.removeGuitar("V95693");

        // TODO: assert inventory.getGuitar("V95693") returns null
        assertNull(inventory.removeGuitar("V95693"));

    }// Zack W.

    // Abby

    // Main flow: inventory size decreases by one after removal
    @Test
    void removeGuitar_shouldDecreaseSizeByOne() {
        // TODO: call inventory.removeGuitar("V95693")
       inventory.removeGuitar("V95693");

        // TODO: assert inventory.getAllGuitars().size() equals 2
        assertEquals(2,inventory.getAllGuitars().size());
    }

    
}