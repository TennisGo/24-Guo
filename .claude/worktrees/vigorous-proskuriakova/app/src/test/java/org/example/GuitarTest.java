package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GuitarTest {

    @Test
    void testConstructorAndGetters() {
        Guitar guitar = new Guitar(
                "SN100",
                999.99,
                Builder.FENDER,
                "Telecaster",
                Type.ELECTRIC,
                Wood.MAPLE,
                Wood.MAPLE
        );

        assertEquals("SN100", guitar.getSerialNumber());
        assertEquals(999.99, guitar.getPrice());
        assertEquals(Builder.FENDER, guitar.getBuilder());
        assertEquals("Telecaster", guitar.getModel());
        assertEquals(Type.ELECTRIC, guitar.getType());
        assertEquals(Wood.MAPLE, guitar.getBackWood());
        assertEquals(Wood.MAPLE, guitar.getTopWood());
    }

    @Test
    void testSetPrice() {
        Guitar guitar = new Guitar(
                "SN101",
                800.0,
                Builder.MARTIN,
                "SG",
                Type.ELECTRIC,
                Wood.ROSEWOOD,
                Wood.ROSEWOOD
        );

        guitar.setPrice(1200.50);
        assertEquals(1200.50, guitar.getPrice());
    }
}