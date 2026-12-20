package com.javacourse;
import java.util.Scanner;

public class Student6 {
    String studentName;
    int studentID;
    double[] marks;

    void inputDetails() {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter student name: ");
        studentName = input.nextLine();

        System.out.print("Enter student ID: ");
        studentID = input.nextInt();

        System.out.print("Enter number of subjects: ");
        int n = input.nextInt();

        marks = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = input.nextDouble();
        }

        input.close();
    }

    double calculateAverageMarks() {
        double total = 0;
        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
        }
        return total / marks.length;
    }

    void displayStudentInfo() {
        double average = calculateAverageMarks();

        System.out.println("\n--- Student Information ---");
        System.out.println("Student Name: " + studentName);
        System.out.println("Student ID: " + studentID);
        System.out.println("Average Marks: " + average);

        if (average >= 50) {
            System.out.println("Status: Pass");
        } else {
            System.out.println("Status: Fail");
        }
    }

    public static void main(String[] args) {
        Student6 student = new Student6();
        student.inputDetails();
        student.displayStudentInfo();
    }
}