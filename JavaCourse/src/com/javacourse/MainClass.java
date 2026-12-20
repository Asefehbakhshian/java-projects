package com.javacourse;

// ===== Class 1: Circle =====
// Note: Defines a circle using its radius and calculates its area.
// Formula: Area = PI × radius × radius
class Circle {
    double radius;                      // attribute: the radius of the circle

    Circle(double radius) {             // constructor: sets the radius
        this.radius = radius;
    }

    double calculateArea() {            // method: returns the area
        return Math.PI * radius * radius;
    }
}

// ===== Class 2: Rectangle =====
// Note: Defines a rectangle using its length and width and calculates its area.
// Formula: Area = length × width
class Rectangle {
    double length;                      // attribute: the length
    double width;                       // attribute: the width

    Rectangle(double length, double width) {   // constructor: sets length and width
        this.length = length;
        this.width = width;
    }

    double calculateArea() {            // method: returns the area
        return length * width;
    }
}

// ===== Class 3: MainClass =====
// Note: Creates Circle and Rectangle objects, calls their
// calculateArea() methods, and displays the results.
public class MainClass {
    public static void main(String[] args) {
        Circle c = new Circle(5);               // circle with radius 5
        Rectangle r = new Rectangle(4, 6);      // rectangle 4 × 6

        System.out.println("Area of Circle: " + c.calculateArea());
        System.out.println("Area of Rectangle: " + r.calculateArea());
    }
}
