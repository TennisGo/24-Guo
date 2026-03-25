package org.example;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class Inventory {

    // CHANGED: was List<Guitar>, now Map<String, Guitar> (key = serialNumber)
    private Map<String, Guitar> guitars;

    public Inventory() {
        guitars = new HashMap<>();
    }

    // addGuitar signature is UNCHANGED — callers need no update
    public void addGuitar(String serialNumber, double price, Builder builder,
                          String model, GuitarType type, Wood backWood, Wood topWood) {
        Guitar guitar = new Guitar(serialNumber, price, builder, model, type, backWood, topWood);
        guitars.put(serialNumber, guitar); // O(1) — direct key insertion
    }

    // CHANGED: now O(1) — direct HashMap lookup instead of linear scan
    public Guitar getGuitar(String serialNumber) {
        return guitars.get(serialNumber); // returns null if key not present
    }

    // search() logic is UNCHANGED — still iterates values for multi-field matching
    public Guitar search(Guitar searchGuitar) {
        for (Guitar guitar : guitars.values()) {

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

    // CHANGED: returns Collection<Guitar> instead of List<Guitar>
    public Collection<Guitar> getAllGuitars() {
        return guitars.values();
    }

    // ─────────────────────────────────────────────────────────────────────────
    // NEW USE CASE: Remove a Guitar from Inventory
    // Students implement this method to make all 5 tests in RemoveGuitarTest pass.
    //
    // Main flow:    find guitar by serialNumber, remove it, return it
    // Alt flow 1:  serialNumber is null or blank  : return null immediately
    // Alt flow 2:  serialNumber not in inventory  : return null
    // ─────────────────────────────────────────────────────────────────────────
    public Guitar removeGuitar(String serialNumber) {

        // TODO A: guard clause
        //   If serialNumber is null OR blank (""), return null immediately..
        if (serialNumber == null || serialNumber == ""){
            return null;
        }
        // Gareth


        // TODO B: check if the key exists
        //   If the map does not contain serialNumber as a key, return null.
        if(!(guitars.containsKey(serialNumber))){
            return null;
        }
        // Abbt

        // TODO C: remove the entry and capture the Guitar object
        //   Hint: Map has a single method that removes a key AND returns its value.
        //   Use it here.

        // TODO D: return the removed Guitar
       
        return guitars.remove(serialNumber);
    }
}