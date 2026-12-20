package com.swingdemo;
import javax.swing.*;
import java.awt.*;

public class BouncingBall extends JPanel {

    int x1 = 50;
    int y1 = 50;
    int dx1 = 5;
    int dy1 = 5;

    int x2 = 200;
    int y2 = 100;
    int dx2 = 4;
    int dy2 = 3;

    int x3 = 250;
    int y3 = 150;
    int dx3 = 5;
    int dy3 = 6;

    int x4 = 350;
    int y4 = 80;
    int dx4 = 3;
    int dy4 = 4;

    int x5 = 100;
    int y5 = 250;
    int dx5 = 6;
    int dy5 = 5;

    int balls = 5;
    int score = 0;

    Timer timer;

    public BouncingBall() {

        timer = new Timer(20, e -> {

            x1 = x1 + dx1;
            y1 = y1 + dy1;
            x2 = x2 + dx2;
            y2 = y2 + dy2;
            x3 = x3 + dx3;
            y3 = y3 + dy3;
            x4 = x4 + dx4;
            y4 = y4 + dy4;
            x5 = x5 + dx5;
            y5 = y5 + dy5;

            // Ball 1
            if (x1 >= getWidth() - 50 || x1 <= 0) {
                dx1 = -dx1;
                score++;
            }
            if (y1 >= getHeight() - 50 || y1 <= 0) {
                dy1 = -dy1;
                score++;
            }

            // Ball 2
            if (x2 >= getWidth() - 50 || x2 <= 0) {
                dx2 = -dx2;
                score++;
            }
            if (y2 >= getHeight() - 50 || y2 <= 0) {
                dy2 = -dy2;
                score++;
            }

            // Ball 3 (size 70)
            if (x3 >= getWidth() - 70 || x3 <= 0) {
                dx3 = -dx3;
                score++;
            }
            if (y3 >= getHeight() - 70 || y3 <= 0) {
                dy3 = -dy3;
                score++;
            }

            // Ball 4
            if (x4 >= getWidth() - 50 || x4 <= 0) {
                dx4 = -dx4;
                score++;
            }
            if (y4 >= getHeight() - 50 || y4 <= 0) {
                dy4 = -dy4;
                score++;
            }

            // Ball 5
            if (x5 >= getWidth() - 50 || x5 <= 0) {
                dx5 = -dx5;
                score++;
            }
            if (y5 >= getHeight() - 50 || y5 <= 0) {
                dy5 = -dy5;
                score++;
            }

            repaint();
        });
    }

    public void reset() {

        x1 = 50;
        y1 = 50;
        x2 = 200;
        y2 = 100;
        x3 = 250;
        y3 = 150;
        x4 = 350;
        y4 = 80;
        x5 = 100;
        y5 = 250;

        score = 0;
        timer.setDelay(20);

        repaint();
    }

    public void increaseSpeed() {

        int delay = timer.getDelay();

        if (delay > 5) {
            timer.setDelay(delay - 5);
        }
    }

    public void decreaseSpeed() {

        int delay = timer.getDelay();

        if (delay < 100) {
            timer.setDelay(delay + 5);
        }
    }

    public void paintComponent(Graphics g) {

        super.paintComponent(g);
        setBackground(Color.BLACK);

        g.setColor(Color.RED);
        g.fillOval(x1, y1, 50, 50);

        g.setColor(Color.BLUE);
        g.fillOval(x2, y2, 50, 50);

        g.setColor(Color.GREEN);
        g.fillOval(x3, y3, 70, 70);

        g.setColor(Color.YELLOW);
        g.fillOval(x4, y4, 50, 50);

        g.setColor(Color.MAGENTA);
        g.fillOval(x5, y5, 50, 50);

        // Display number of balls and score
        g.setColor(Color.WHITE);
        g.drawString("Balls: " + balls, 10, 20);
        g.drawString("Score: " + score, 10, 40);
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("5 Bouncing Balls");

        BouncingBall ballPanel = new BouncingBall();

        JButton startButton = new JButton("Start");
        JButton stopButton = new JButton("Stop");
        JButton resetButton = new JButton("Reset");
        JButton speedButton = new JButton("Increase Speed");
        JButton slowButton = new JButton("Decrease Speed");

        startButton.addActionListener(e -> ballPanel.timer.start());
        stopButton.addActionListener(e -> ballPanel.timer.stop());
        resetButton.addActionListener(e -> ballPanel.reset());
        speedButton.addActionListener(e -> ballPanel.increaseSpeed());
        slowButton.addActionListener(e -> ballPanel.decreaseSpeed());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(speedButton);
        buttonPanel.add(slowButton);

        frame.add(ballPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.setSize(650, 450);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
    }
}