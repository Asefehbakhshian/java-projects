package com.javacourse;
import java.util.Scanner;
public class GradeCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter grade (A, B, C, D, F): ");
        char grade = sc.next().toUpperCase().charAt(0);

        switch (grade) {

            case 'A':
                System.out.println("Excellent");
                break;

            case 'B':
                System.out.println("Very Good");
                break;

            case 'C':
                System.out.println("Good");
                break;

            case 'D':
                System.out.println("Pass");
                break;

            case 'F':
                System.out.println("Fail");
                break;

            default:
                System.out.println("Invalid Grade");
        }

        sc.close();
	}

}
