package com.swingdemo;
import javax.swing.*;

public class MyWindow {

    public static void main(String[] args) {

        JFrame frame = new JFrame("My First Swing App");

        JButton button = new JButton("Click Me");

        frame.add(button);

        frame.setSize(400, 300);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
        button.addActionListener(e -> {

            JOptionPane.showMessageDialog(

                frame, "Welcome to Java Swing!"

            );

        });
    }
}
