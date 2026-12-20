package com.javacourse;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Scanner;

public class LibraryManagement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		  // Collections
        LinkedList<String> books = new LinkedList<>();          // available books
        HashSet<Integer> members = new HashSet<>();             // unique member IDs
        HashMap<Integer, String> borrowed = new HashMap<>();    // member ID -> borrowed book

        // A few starting books
        books.add("Java Basics");
        books.add("Data Structures");
        books.add("Clean Code");

        int choice = 0;

        while (choice != 8) {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Add a new book");
            System.out.println("2. Display available books");
            System.out.println("3. Register a library member");
            System.out.println("4. Check member registration");
            System.out.println("5. Issue a book");
            System.out.println("6. Return a book");
            System.out.println("7. Display borrowed books");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            case 1:
                System.out.print("Enter book name: ");
                String newBook = sc.nextLine();
                books.add(newBook);
                System.out.println(newBook + " added to the library.");
                break;

            case 2:
                if (books.isEmpty()) {
                    System.out.println("No books available.");
                } else {
                    System.out.println("Available books: " + books);
                }
                break;
            case 3:
                System.out.print("Enter member ID: ");
                int newId = sc.nextInt();
                sc.nextLine();

                if (members.contains(newId)) {
                    System.out.println("Member " + newId + " is already registered.");
                } else {
                    members.add(newId);
                    System.out.println("Member " + newId + " registered.");
                }
                break;
            case 4:
                System.out.print("Enter member ID to check: ");
                int checkId = sc.nextInt();
                sc.nextLine();

                if (members.contains(checkId)) {
                    System.out.println("Member " + checkId + " is already registered. Duplicate registration is not allowed.");
                } else {
                    System.out.println("Member " + checkId + " is not registered yet.");
                }
                break;
            case 5:
                System.out.print("Enter member ID: ");
                int issueId = sc.nextInt();
                sc.nextLine();

                if (!members.contains(issueId)) {
                    System.out.println("Member is not registered.");
                } else if (borrowed.containsKey(issueId)) {
                    System.out.println("This member already has a book: " + borrowed.get(issueId));
                } else {
                    System.out.print("Enter book name: ");
                    String issueBook = sc.nextLine();

                    if (books.contains(issueBook)) {
                        books.remove(issueBook);
                        borrowed.put(issueId, issueBook);
                        System.out.println(issueBook + " issued to member " + issueId);
                    } else {
                        System.out.println("Book is not available.");
                    }
                }
                break;
            case 6:
                System.out.print("Enter member ID: ");
                int returnId = sc.nextInt();
                sc.nextLine();

                if (borrowed.containsKey(returnId)) {
                    String returnBook = borrowed.get(returnId);
                    borrowed.remove(returnId);
                    books.add(returnBook);
                    System.out.println(returnBook + " returned by member " + returnId);
                } else {
                    System.out.println("This member has no borrowed book.");
                }
                break;
            case 7:
                if (borrowed.isEmpty()) {
                    System.out.println("No books are borrowed.");
                } else {
                    System.out.println("Borrowed books (Member ID = Book): " + borrowed);
                }
                break;
                case 8:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }
}