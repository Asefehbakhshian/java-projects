package com.javacourse;

public class BonusCheck {
	 

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int salary = 5000;
	     int workingDays = 22;

	     if (salary >= 4000) {
	         System.out.println("Salary condition passed");

	         if (workingDays >= 20) {
	             System.out.println("Employee is eligible for bonus");
	         } else {
	             System.out.println("Not eligible: Insufficient working days");
	         }

	     } else {
	         System.out.println("Not eligible: Salary is too low");
	     }

	}

}
