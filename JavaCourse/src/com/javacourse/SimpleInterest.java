package com.javacourse;
import java.util.Scanner;
public class SimpleInterest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String name = input.nextLine();

        System.out.print("Enter principal amount: ");
        double principal = input.nextDouble();

        System.out.print("Enter annual interest rate: ");
        double rate = input.nextDouble();

        System.out.print("Enter time in years: ");
        double time = input.nextDouble();

        double simpleInterest = (principal * rate * time) / 100;

        System.out.println("\n--- Simple Interest Details ---");

        System.out.println("Customer Name: " + name);
        System.out.printf("Principal Amount: $%.2f%n" , principal);
        System.out.printf("Interest Rate: %.2f%%%n" , rate);
        System.out.printf("Time: %.2f years%n" , time);
        System.out.printf("Simple Interest: $%.2f%n" , simpleInterest);

        input.close();
	}

}
