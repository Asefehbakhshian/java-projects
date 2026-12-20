package com.javacourse;
public class StudentInfo {
    String name;    // attributes
    int id;
    double grade;

    void display() {   // method
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Grade: " + grade);
    }

    public static void main(String[] args) {
        StudentInfo s1 = new StudentInfo();   // create object
        s1.name = "Sara";                     // set attributes
        s1.id = 101;
        s1.grade = 88.5;
        s1.display();                         // call method
    }
}
