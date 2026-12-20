package com.javacourse;

// Class: the blueprint
public class Car1 {
    String brand;
    String color;
    int speed;

    void start() {
        System.out.println(brand + " is starting.");
    }

    void display() {
        System.out.println("Brand: " + brand + ", Color: " + color + ", Speed: " + speed);
    }

    public static void main(String[] args) {
        // Objects: real instances of the class
        Car1 car1 = new Car1();
        car1.brand = "Toyota";
        car1.color = "Red";
        car1.speed = 120;

        Car1 car2 = new Car1();
        car2.brand = "Honda";
        car2.color = "Blue";
        car2.speed = 100;

        car1.start();
        car1.display();
        car2.start();
        car2.display();
    }
}