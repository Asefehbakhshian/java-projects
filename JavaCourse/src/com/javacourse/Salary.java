package com.javacourse;

public class Salary {
    public static void main(String[] args) {

        int salary = 4500;

        if (salary >= 5000) {
            System.out.println("Grade A");
        } else if (salary >= 4000) {
            System.out.println("Grade B");
        } else if (salary >= 3000) {
            System.out.println("Grade C");
        } else {
            System.out.println("Grade D");
        }
    }
}
