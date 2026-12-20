package com.javacourse;
import java.util.ArrayList;
public class StudentList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> students = new ArrayList<>();

        students.add("John");
        students.add("David");
        students.add("Simran");
        students.add("Ali");
        students.add("Sarah");

        System.out.println(students);

        System.out.println(students.get(1));

        students.remove("David");

        System.out.println(students);
	}
}