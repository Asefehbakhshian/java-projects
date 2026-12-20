package com.javacourse;
import java.util.Scanner;
public class TemperatureConverter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        double fahrenheit = (celsius * 9.0 / 5) + 32;

        System.out.println("\n--- Temperature Conversion ---");

        System.out.printf("Celsius: %.2f°C%n" , celsius);
        System.out.printf("Fahrenheit: %.2f°F%n" , fahrenheit);

        input.close();
	}

}
