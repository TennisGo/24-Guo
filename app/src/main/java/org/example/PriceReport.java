package org.example;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

// CRC role: Controller
//
// Responsibilities:
//   - Gets all guitars from inventory
//   - Sorts guitars by price (low to high)
//   - Formats each guitar as a readable text line
//   - Returns the complete report as a String
//
// Collaborators:
//   - Inventory  (to get all guitars)
//   - Guitar     (to read price, builder, model, serial number)
//
// Notice: Inventory and Guitar are NOT changed to add this feature.
// This class is the entire change.

public class PriceReport {

    private Inventory inventory;

    // price report takse an inventory as its input
    public PriceReport(Inventory inventory) {
        this.inventory = inventory;
    }

    // generate() is the only public method.
    // It returns the full report as one String, with one guitar per line.
    // Example output:
    //
    //   Price Report
    //   ------------
    //   $1499.95  FENDER Stratocastor (V95693)
    //   $1549.95  FENDER Stratocastor (V9512)
    //   $5495.95  MARTIN D-18 (122784)
    //
    public String generate() {

        // Step 1: get all guitars from inventory as a Collection
        // TODO 1: call inventory.getAllGuitars() and store in a variable

        // Step 2: copy into a List, name the List sorted
        // initialize the list with the collection of guitars
        // because we can not sort a HashMap
        // TODO 2: create a new ArrayList from the collection above

        // Step 3: sort the list by price, lowest first
        // this step has been completed for you, just uncomment the line below
        //sorted.sort((a, b) -> Double.compare(a.getPrice(), b.getPrice()));

        // Step 4: build the report string
        // TODO 4a: create a StringBuilder called sb
        // TODO 4b: append "Price Report\n"
        // TODO 4c: append "------------\n"
        // TODO 4d: loop over the sorted list
        //          for each guitar, append one line to sb;
        //          

        // Step 5: return the finished string

        return ""; // replace this once all TODOs are done
    }
}
