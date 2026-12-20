package com.javacourse;

public class Employee1 {
	 int id;
	    String name;
	    double salary;
	    Employee1() {
	        this(101, "John");
	    }
	    Employee1(int id, String name) {
	        this(id, name, 50000);
	    }
	    Employee1(int id, String name, double salary) {
	        this.id = id;
	        this.name = name;
	        this.salary = salary;
	    }
	    void display() {
	        System.out.println(id + " " + name + " " + salary);
	    }
	    public static void main(String[] args) {
	        Employee1 e1 = new Employee1();
	        e1.display();
	    }
	}
