package com.javacourse;
import java.util.ArrayList;

public class LanguageList {
    public static void main(String[] args) {

        ArrayList<String> languages = new ArrayList<>();

        languages.add("Java");
        languages.add("Python");
        languages.add("C++");
        languages.add("PHP");

        System.out.println("Original list: " + languages);

        languages.set(1, "JavaScript");

        System.out.println("Updated list: " + languages);
    }
}
