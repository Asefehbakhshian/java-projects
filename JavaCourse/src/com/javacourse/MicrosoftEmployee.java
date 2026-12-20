package com.javacourse;

import java.util.Scanner;

public class MicrosoftEmployee {
    private int employeeId;        // private variables
    private String employeeName;
    private double salary;

    void inputDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        employeeId = sc.nextInt();
        sc.nextLine();   // clear the Enter key left after the number

        System.out.print("Enter Employee Name: ");
        employeeName = sc.nextLine();

        System.out.print("Enter Salary: ");
        salary = sc.nextDouble();
    }

    double calculateBonus() {
        if (salary > 50000) {
            return salary * 0.20;   // 20%
        } else if (salary > 30000) {
            return salary * 0.10;   // 10%
        } else {
            return salary * 0.05;   // 5%
        }
    }

    void display() {
        double bonus = calculateBonus();
        double total = salary + bonus;

        System.out.println("\n--- Employee Details ---");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + total);
    }

    public static void main(String[] args) {
        MicrosoftEmployee emp = new MicrosoftEmployee();   // create object
        emp.inputDetails();
        emp.display();
    }
}
