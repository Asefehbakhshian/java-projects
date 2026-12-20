package com.swingdemo;
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public class StudentRegistration {

    public static void main(String[] args) {

        // Create the window
        JFrame frame = new JFrame("Student Info Form");

        // Labels
        JLabel idLabel = new JLabel("Student ID");
        JLabel firstNameLabel = new JLabel("First Name");
        JLabel lastNameLabel = new JLabel("Last Name");
        JLabel emailLabel = new JLabel("Email");
        JLabel phoneLabel = new JLabel("Phone Number");
        JLabel genderLabel = new JLabel("Gender");
        JLabel courseLabel = new JLabel("Course");

        // Text fields
        JTextField idField = new JTextField();
        JTextField firstNameField = new JTextField();
        JTextField lastNameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();

        // Gender dropdown
        String genders[] = {"Female", "Male", "Other"};
        JComboBox<String> genderBox = new JComboBox<>(genders);

        // Course dropdown (Hadoop first)
        String courses[] = {"Hadoop", "Java", "Python", "SQL Server"};
        JComboBox<String> courseBox = new JComboBox<>(courses);

        // Buttons
        JButton clearButton = new JButton("Clear");
        JButton submitButton = new JButton("Submit");
        JButton cancelButton = new JButton("Cancel");

        // Panel for the fields: 7 rows, 2 columns
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));

        formPanel.add(idLabel);
        formPanel.add(idField);

        formPanel.add(firstNameLabel);
        formPanel.add(firstNameField);

        formPanel.add(lastNameLabel);
        formPanel.add(lastNameField);

        formPanel.add(emailLabel);
        formPanel.add(emailField);

        formPanel.add(phoneLabel);
        formPanel.add(phoneField);

        formPanel.add(genderLabel);
        formPanel.add(genderBox);

        formPanel.add(courseLabel);
        formPanel.add(courseBox);

        // Panel for the buttons: 1 row, 3 columns
        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 10, 10));

        buttonPanel.add(clearButton);
        buttonPanel.add(submitButton);
        buttonPanel.add(cancelButton);

        // Put the fields in the middle and the buttons at the bottom
        frame.setLayout(new BorderLayout(10, 10));
        frame.add(formPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        // Check the name, then show a message when Submit is clicked
        submitButton.addActionListener(e -> {
            String firstName = firstNameField.getText();

            if (firstName.isEmpty()) {
                JOptionPane.showMessageDialog(frame,
                        "Name field cannot be empty!",
                        "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, "Registration Successful");
            }
        });

        // Empty all fields when Clear is clicked
        clearButton.addActionListener(e -> {
            idField.setText("");
            firstNameField.setText("");
            lastNameField.setText("");
            emailField.setText("");
            phoneField.setText("");
            genderBox.setSelectedIndex(0);
            courseBox.setSelectedIndex(0);
        });

        // Close the form when Cancel is clicked
        cancelButton.addActionListener(e -> {
            frame.dispose();
        });

        // Window settings
        frame.setSize(400, 360);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}