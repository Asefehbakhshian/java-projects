package com.javacourse;
import java.util.HashMap;

public class StudentMap {
    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Asefeh");
        students.put(102, "Raj");
        students.put(103, "Ali");

        System.out.println(students.get(102));
        System.out.println(students);
    }
}
