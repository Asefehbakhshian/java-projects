package com.javacourse;

public class Employee {
	 int empId;       // attributes
	    String name;
	    void display() {   // method
	        System.out.println("Employee ID: " + empId);
	        System.out.println("Name: " + name);
	    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e1 = new Employee();   // create object
        e1.empId = 101;                 // set attributes
        e1.name = "Asefeh";
        e1.display();                   // call method

	}

}
