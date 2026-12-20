package com.swingdemo;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class StudentRegistration1 {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Registration Form");
        frame.setSize(450, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);

        // Full Name
        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setBounds(40, 40, 100, 25);
        frame.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(160, 40, 220, 25);
        frame.add(nameField);

        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(40, 90, 100, 25);
        frame.add(emailLabel);

        JTextField emailField = new JTextField();
        emailField.setBounds(160, 90, 220, 25);
        frame.add(emailField);

        // Phone
        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(40, 140, 100, 25);
        frame.add(phoneLabel);

        JTextField phoneField = new JTextField();
        phoneField.setBounds(160, 140, 220, 25);
        frame.add(phoneField);
        // Program (dropdown)
        JLabel programLabel = new JLabel("Program:");
        programLabel.setBounds(40, 190, 100, 25);
        frame.add(programLabel);

        String[] programs = {"-- Select --", "Computer Science", "Business", "Data Analytics", "Nursing"};
        JComboBox<String> programBox = new JComboBox<>(programs);
        programBox.setBounds(160, 190, 220, 25);
        frame.add(programBox);

        // Register button
        JButton registerButton = new JButton("Register");
        registerButton.setBounds(160, 250, 120, 35);
        frame.add(registerButton);
     // ===== Styling =====
        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font fieldFont = new Font("Arial", Font.PLAIN, 14);
        Color bgColor = new Color(230, 240, 250);     // light blue
        Color darkBlue = new Color(25, 55, 109);      // dark blue

        // Window background
        frame.getContentPane().setBackground(bgColor);

        // Labels: bold, dark blue
        nameLabel.setFont(labelFont);
        emailLabel.setFont(labelFont);
        phoneLabel.setFont(labelFont);
        programLabel.setFont(labelFont);

        nameLabel.setForeground(darkBlue);
        emailLabel.setForeground(darkBlue);
        phoneLabel.setForeground(darkBlue);
        programLabel.setForeground(darkBlue);

        // Text boxes and dropdown
        nameField.setFont(fieldFont);
        emailField.setFont(fieldFont);
        phoneField.setFont(fieldFont);
        programBox.setFont(fieldFont);

        // Button: dark blue with white text
        registerButton.setFont(labelFont);
        registerButton.setBackground(darkBlue);
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        // ===== Button action =====
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String name = nameField.getText();
                String email = emailField.getText();
                String phone = phoneField.getText();
                String program = (String) programBox.getSelectedItem();

                if (name.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame,
                            "Please enter your full name.",
                            "Missing Name", JOptionPane.ERROR_MESSAGE);

                } else if (email.trim().isEmpty() || !email.contains("@") || !email.contains(".")) {
                    JOptionPane.showMessageDialog(frame,
                            "Please enter a valid email address (example: name@email.com).",
                            "Invalid Email", JOptionPane.ERROR_MESSAGE);

                } else if (!phone.matches("\\d{10}")) {
                    JOptionPane.showMessageDialog(frame,
                            "Phone number must be exactly 10 digits.",
                            "Invalid Phone", JOptionPane.ERROR_MESSAGE);

                } else if (programBox.getSelectedIndex() == 0) {
                    JOptionPane.showMessageDialog(frame,
                            "Please select a program.",
                            "Missing Program", JOptionPane.WARNING_MESSAGE);

                } else {
                    JOptionPane.showMessageDialog(frame,
                            "Registration successful!\n\n"
                            + "Name: " + name + "\n"
                            + "Email: " + email + "\n"
                            + "Phone: " + phone + "\n"
                            + "Program: " + program,
                            "Success", JOptionPane.INFORMATION_MESSAGE);

                    // Clear the form for the next student
                    nameField.setText("");
                    emailField.setText("");
                    phoneField.setText("");
                    programBox.setSelectedIndex(0);
                }
            }
        });
        frame.setVisible(true);
    }
}
