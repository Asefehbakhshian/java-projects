package com.javacourse;
import java.util.Scanner;
public class NetSalaryCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner input = new Scanner(System.in);

	        System.out.print("Enter employee name: ");
	        String name = input.nextLine();

	        System.out.print("Enter annual salary: ");
	        double annualSalary = input.nextDouble();

	        double monthlySalary = annualSalary / 12;

	        System.out.print("Enter monthly tax: ");
	        double monthlyTax = input.nextDouble();

	        double netSalary = monthlySalary - monthlyTax;

	        System.out.println("\n--- Employee Salary Details ---");

	        System.out.println("Name: " + name);
	        System.out.println("Annual Salary: $" + annualSalary);
	        System.out.printf("Monthly Gross Salary: $%.2f%n" , monthlySalary);
	        System.out.println("Monthly Tax: $" + monthlyTax);
	        System.out.printf("Net Monthly Salary: $%.2f%n" , netSalary);

	        input.close();
	}

}
