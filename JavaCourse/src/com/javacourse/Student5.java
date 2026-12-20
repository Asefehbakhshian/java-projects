package com.javacourse;
public class Student5 {
	    int studentId;
	    String studentName;
	    double marks;
	    // Parameterized Constructor
	    Student5(int id, String name, double marks) {
	        this.studentId = id;
	        this.studentName = name;
	        this.marks = marks;  }
	    // Copy Constructor
	    Student5(Student5 s) {
	        this.studentId = s.studentId;
	        this.studentName = s.studentName;
	        this.marks = s.marks;  }
	    void display() {
	        System.out.println("Student ID: " + studentId);
	        System.out.println("Student Name: " + studentName);
	        System.out.println("Marks: " + marks);}
	    public static void main(String[] args) {
	        Student5 s1 = new Student5(101, "John", 85.5);
	        // Copy s1 into s2
	        Student5 s2 = new Student5(s1);
	        System.out.println("Original Object:");
	        s1.display();
	        System.out.println("\nCopied Object:");
	        s2.display();
	    }
}