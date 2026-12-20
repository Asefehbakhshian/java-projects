package com.javacourse;

public class Calculator1 {
	// Method 1: adds two integers
    int add(int a, int b) {
        return a + b;
    }

    // Method 2: adds three integers
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // Method 3: adds two double numbers
    double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        Calculator1 calc = new Calculator1();   // create object

        System.out.println(calc.add(5, 10));       // calls Method 1
        System.out.println(calc.add(5, 10, 15));   // calls Method 2
        System.out.println(calc.add(5.5, 10.5));     // calls Method 3
    }
}