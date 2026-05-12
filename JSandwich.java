// JSandwich.java
//package com.mycompany.jsandwich;

import javax.swing.*;
import java.awt.*;

public class JSandwich extends JFrame {
    private final String[] ingredients = {"Chicken", "Turkey", "Veggie"};
    private final double[] prices = {14.50, 15.00, 12.75};
    private final String[] breads = {"White", "Wheat", "Rye", "Sourdough"};
    private JLabel priceLabel;

    public JSandwich() {
        setTitle("Sublime Sandwich Shop");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));

        JLabel ingLabel = new JLabel("Ingredient:");
        JList<String> ingList = new JList<>(ingredients);
        ingList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        ingList.setSelectedIndex(0);
        JScrollPane ingScroll = new JScrollPane(ingList);
        ingScroll.setPreferredSize(new Dimension(120, 80));

        JLabel breadLabel = new JLabel("Bread:");
        JList<String> breadList = new JList<>(breads);
        breadList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        breadList.setSelectedIndex(0);
        JScrollPane breadScroll = new JScrollPane(breadList);
        breadScroll.setPreferredSize(new Dimension(120, 100));

        priceLabel = new JLabel("Price: R0.00");
        priceLabel.setFont(new Font("SansSerif", Font.BOLD, 16));

        add(ingLabel); add(ingScroll);
        add(breadLabel); add(breadScroll);
        add(priceLabel);

        ingList.addListSelectionListener(e -> {
            int i = ingList.getSelectedIndex();
            priceLabel.setText(String.format("Price: R%.2f", i >= 0 ? prices[i] : 0.0));
        });

        priceLabel.setText("Price: R5.50");
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new JSandwich());
    }
}