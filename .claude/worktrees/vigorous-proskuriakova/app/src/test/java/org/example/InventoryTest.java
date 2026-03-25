package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InventoryTest {

    @Test
    void testGetGuitar() {
        Inventory inventory = new Inventory();
        inventory.addGuitar("SN001", 1500.0, Builder.FENDER, "Stratocaster", Type.ELECTRIC, Wood.MAPLE, Wood.MAPLE);

        Guitar guitar = inventory.getGuitar("SN001");

        assertNotNull(guitar);
        assertEquals(Builder.FENDER, guitar.getBuilder());
        assertEquals("Stratocaster", guitar.getModel());
    }

    @Test
    void testSearch() {
        Inventory inventory = new Inventory();
        inventory.addGuitar("SN001", 1500.0, Builder.FENDER, "Stratocaster", Type.ELECTRIC, Wood.MAPLE, Wood.MAPLE);

        Guitar searchTemplate = new Guitar(null, 0.0, Builder.FENDER, "Stratocaster", Type.ELECTRIC, null, null);
        Guitar result = inventory.search(searchTemplate);

        assertNotNull(result);
        assertEquals("SN001", result.getSerialNumber());
    }

    @Test
    void testSearchNotFound() {
        Inventory inventory = new Inventory();
        inventory.addGuitar("SN001", 1500.0, Builder.FENDER, "Stratocaster", Type.ELECTRIC, Wood.MAPLE, Wood.MAPLE);

        Guitar searchTemplate = new Guitar(null, 0.0, Builder.MARTIN, "D-28", Type.ACOUSTIC, Wood.ROSEWOOD, Wood.ROSEWOOD);
        Guitar result = inventory.search(searchTemplate);

        assertNull(result);
    }
}
