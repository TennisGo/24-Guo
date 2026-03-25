package org.example;

import javax.swing.*;
// import java.awt.*;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import org.example.GuitarType;

public class InventoryUI extends JFrame {

    private final Inventory inventory;

    private JTextField serialField, priceField, builderField, modelField, typeField, backWoodField, topWoodField;
    private JTextField searchBuilderField, searchModelField, searchTypeField, searchBackWoodField, searchTopWoodField;
    private JTextArea resultArea;

    public InventoryUI() {
        inventory = new Inventory();

        setTitle("Guitar Inventory");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        

        initUI();
        pack();
        setResizable(false);
    }

    private void initUI() {
        JPanel panel = new JPanel(new BorderLayout());

        panel.add(createInputPanel(), BorderLayout.NORTH);
        panel.add(createSearchPanel(), BorderLayout.CENTER);
        panel.add(createResultPanel(), BorderLayout.SOUTH);

        add(panel);
    }
    // add guitar's panel, nothing needs to be changed
    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridLayout(8, 2, 5, 5));

        serialField = new JTextField();
        priceField = new JTextField();
        builderField = new JTextField();
        modelField = new JTextField();
        typeField = new JTextField();
        backWoodField = new JTextField();
        topWoodField = new JTextField();

        panel.add(new JLabel("Serial Number:"));
        panel.add(serialField);
        panel.add(new JLabel("Price:"));
        panel.add(priceField);
        panel.add(new JLabel("Builder:"));
        panel.add(builderField);
        panel.add(new JLabel("Model:"));
        panel.add(modelField);
        panel.add(new JLabel("Type:"));
        panel.add(typeField);
        panel.add(new JLabel("Back Wood:"));
        panel.add(backWoodField);
        panel.add(new JLabel("Top Wood:"));
        panel.add(topWoodField);

        JButton addButton = new JButton("Add Guitar");
        addButton.addActionListener(e -> addGuitar());

        panel.add(addButton);

        return panel;
    }

    // search guitar's panel
    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));

        searchBuilderField = new JTextField();
        searchModelField = new JTextField();
        searchTypeField = new JTextField();
        searchBackWoodField = new JTextField();
        searchTopWoodField = new JTextField();

        panel.add(new JLabel("Search Builder:"));
        panel.add(searchBuilderField);

        panel.add(new JLabel("Search Model:"));
        panel.add(searchModelField);

        panel.add(new JLabel("Search Type:"));
        panel.add(searchTypeField);

        panel.add(new JLabel("Search Back Wood:"));
        panel.add(searchBackWoodField);

        panel.add(new JLabel("Search Top Wood:"));
        panel.add(searchTopWoodField);

        JButton searchButton = new JButton("Find Guitar");
        searchButton.addActionListener(e -> searchGuitar(
        ));

        panel.add(searchButton);

        panel.add(new JLabel(""));  

        return panel;
}

    private JPanel createResultPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        resultArea = new JTextArea(8, 40);
        resultArea.setEditable(false);

        panel.add(new JScrollPane(resultArea), BorderLayout.CENTER);

        return panel;
    }
    // add guitar should still have the string fields
    private void addGuitar() {
        try {
            String serialNumber = serialField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            Builder builder = Builder.valueOf(builderField.getText().trim().toUpperCase());
            String model = modelField.getText().trim();
            GuitarType type = GuitarType.valueOf(typeField.getText().trim().toUpperCase());
            Wood backWood = Wood.valueOf(backWoodField.getText().trim().toUpperCase());
            Wood topWood = Wood.valueOf(topWoodField.getText().trim().toUpperCase());

            inventory.addGuitar(
                    serialNumber,
                    price,
                    builder,
                    model,
                    type,
                    backWood,
                    topWood
            );

            resultArea.setText("Guitar added successfully.");
        } catch (IllegalArgumentException e) {
            resultArea.setText("Invalid enum value. Use values like FENDER, MARTIN, ACOUSTIC, ELECTRIC, MAHOGANY, MAPLE.");
        } catch (Exception e) {
            resultArea.setText("Error: " + e.getMessage());
        }
    }

    private void searchGuitar() {
        try {
            Builder builder = searchBuilderField.getText().trim().isEmpty()
                    ? null
                    : Builder.valueOf(searchBuilderField.getText().trim().toUpperCase());

            String model = searchModelField.getText().trim();

            GuitarType type = searchTypeField.getText().trim().isEmpty()
                    ? null
                    : GuitarType.valueOf(searchTypeField.getText().trim().toUpperCase());

            Wood backWood = searchBackWoodField.getText().trim().isEmpty()
                    ? null
                    : Wood.valueOf(searchBackWoodField.getText().trim().toUpperCase());

            Wood topWood = searchTopWoodField.getText().trim().isEmpty()
                    ? null
                    : Wood.valueOf(searchTopWoodField.getText().trim().toUpperCase());

            Guitar searchTemplate = new Guitar(
                    null,
                    0.0,
                    builder,
                    model,
                    type,
                    backWood,
                    topWood
            );

            Guitar guitar = inventory.search(searchTemplate);

            if (guitar != null) {
                resultArea.setText(
                        "Found:\n" +
                        guitar.getBuilder() + " " + guitar.getModel() + "\n" +
                        "Serial: " + guitar.getSerialNumber() + "\n" +
                        "Type: " + guitar.getType() + "\n" +
                        "Back Wood: " + guitar.getBackWood() + "\n" +
                        "Top Wood: " + guitar.getTopWood() + "\n" +
                        "Price: " + guitar.getPrice()
                );
            } else {
                resultArea.setText("No matching guitar found.");
            }
        } catch (IllegalArgumentException e) {
            resultArea.setText("Invalid search value. Leave fields blank or use valid enum names.");
        } catch (Exception e) {
            resultArea.setText("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new InventoryUI().setVisible(true);
        });
    }
}