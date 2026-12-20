package com.swingdemo;

import javax.swing.*;
import java.awt.Color;
import java.awt.FlowLayout;
import java.time.LocalDate;

public class ButtonDemo {

    public static void main(String[] args) {

        // Create the window
        JFrame frame = new JFrame("Exercise 2 - Three Buttons");
        frame.getContentPane().setBackground(new Color(255, 255, 224));
        frame.setLayout(new FlowLayout());
        frame.setSize(400, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // Say Hello button (light blue)
        JButton helloButton = new JButton("Say Hello");
        styleButton(helloButton, new Color(205, 228, 255));
        helloButton.addActionListener(e ->
            showLavenderMessage(frame, "Welcome to Java!")
        );

        // Show Date button (light green)
        JButton dateButton = new JButton("Show Date");
        styleButton(dateButton, new Color(210, 240, 215));
        dateButton.addActionListener(e ->
            showLavenderMessage(frame, "Today's date is: " + LocalDate.now())
        );

        // Exit button (light pink)
        JButton exitButton = new JButton("Exit");
        styleButton(exitButton, new Color(255, 215, 215));
        exitButton.addActionListener(e ->
            System.exit(0)
        );

        frame.add(helloButton);
        frame.add(dateButton);
        frame.add(exitButton);

        frame.setVisible(true);
    }

    // Gives a button its background color
    static void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
    }

    // Shows a message pop-up with a lavender background
    static void showLavenderMessage(JFrame frame, String message) {
        Color lavender = new Color(230, 220, 250);
        UIManager.put("OptionPane.background", lavender);
        UIManager.put("Panel.background", lavender);
        JOptionPane.showMessageDialog(frame, message);
    }
}