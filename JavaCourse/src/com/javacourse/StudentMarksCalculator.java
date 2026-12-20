package com.javacourse;
import java.util.Scanner;
public class StudentMarksCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = input.nextLine();

        System.out.print("Enter marks for subject 1: ");
        double mark1 = input.nextDouble();

        System.out.print("Enter marks for subject 2: ");
        double mark2 = input.nextDouble();

        System.out.print("Enter marks for subject 3: ");
        double mark3 = input.nextDouble();

        double total = mark1 + mark2 + mark3;
        double average = total / 3;

        System.out.println("\n--- Student Results ---");

        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + average);

        input.close();
	}

}
