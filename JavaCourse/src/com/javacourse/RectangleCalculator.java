package com.javacourse;
import java.util.Scanner;
public class RectangleCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);

        System.out.print("Enter rectangle length: ");
        double length = input.nextDouble();

        System.out.print("Enter rectangle width: ");
        double width = input.nextDouble();

        double area = length * width;
        double perimeter = 2 * (length + width);

        System.out.println("\n--- Rectangle Results ---");

        System.out.printf("Length: %.2f%n" , length);
        System.out.printf("Width: %.2f%n" , width);
        System.out.printf("Area: %.2f%n" , area);
        System.out.printf("Perimeter: %.2f%n" , perimeter);

        input.close();

	}

}
