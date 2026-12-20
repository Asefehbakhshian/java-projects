package com.javacourse;

public class Car {
    String brand;   // attributes
    String model;
    int year;

    void display() {   // method
        System.out.println(brand + " " + model + " " + year);
    }

    public static void main(String[] args) {
        Car car1 = new Car();   // create object
        car1.brand = "Toyota";  // set attributes
        car1.model = "Corolla";
        car1.year = 2020;
        car1.display();         // call method
    }
}
