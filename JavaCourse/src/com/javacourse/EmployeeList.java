package com.javacourse;
import java.util.ArrayList;
public class EmployeeList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  ArrayList<String> employees = new ArrayList<>();

	        employees.add("John");
	        employees.add("David");
	        employees.add("Simran");
	        employees.add("Ali");
	        employees.add("Sarah");

	        // Display the list
	        System.out.println("Employees: " + employees);

	        // Remove all elements
	        employees.clear();

	        // Check if empty
	        System.out.println("Is the list empty? " + employees.isEmpty());

	        // Display final size
	        System.out.println("Final size: " + employees.size());
	    }
	}