package com.javacourse;

public class Book {
	String title = "The Little Princess";    // default variable (no access modifier)
	void display() {
        System.out.println("Title: " + title);
    }

    public static void main(String[] args) {
        Book b1 = new Book();          // create object
    b1.display();                  // call method
    }
}
