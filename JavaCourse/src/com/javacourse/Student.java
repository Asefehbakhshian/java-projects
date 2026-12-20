package com.javacourse;

public class Student {
	 public static void main(String[] args) {

	        int marks = 50;
	        int attendance = 80;

	        if (marks >= 60) {
	            System.out.println("Marks condition passed");

	            if (attendance >= 75) {
	                System.out.println("Student passed the course");
	            } else {
	                System.out.println("Fail: Attendance is too low");
	            }

	        } else {
	            System.out.println("Fail: Marks are too low");
	        }
	    }
	}
