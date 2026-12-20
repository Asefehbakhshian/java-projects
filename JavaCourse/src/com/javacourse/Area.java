package com.javacourse;

public class Area {

	 // 1. Rectangle: two parameters
    double calculate(double length, double width) {
        return length * width;
    }

    // 2. Square: one int parameter
    int calculate(int side) {
        return side * side;
    }

    // 3. Circle: one double parameter
    double calculate(double radius) {
        return 3.14 * radius * radius;
    }

    public static void main(String[] args) {
        Area a = new Area();   // create object

        System.out.println("Area of rectangle: " + a.calculate(5.0, 4.0));
        System.out.println("Area of square: " + a.calculate(6));
        System.out.println("Area of circle: " + a.calculate(3.0));
    }
}