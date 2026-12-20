package com.javacourse;
import java.util.ArrayList;
public class EmptyCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> students = new ArrayList<>();

        // Check before adding
        System.out.println("Is the list empty? " + students.isEmpty());

        students.add("John");
        students.add("Simran");
        students.add("Ali");

        // Check after adding
        System.out.println("Is the list empty? " + students.isEmpty());

        // Display all names
        System.out.println("Student names: " + students);
    }
}
