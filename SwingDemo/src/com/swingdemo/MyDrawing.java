package com.swingdemo;
import javax.swing.*;
import java.awt.*;

public class MyDrawing extends JPanel {

    public void paintComponent(Graphics g) {

        super.paintComponent(g);

        g.setColor(Color.RED);

        g.fillOval(150, 170, 70, 80);
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("My Drawing");

        frame.add(new MyDrawing());

        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
