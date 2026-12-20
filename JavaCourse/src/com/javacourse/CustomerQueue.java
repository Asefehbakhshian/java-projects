package com.javacourse;
import java.util.LinkedList;
import java.util.Queue;

public class CustomerQueue {

    public static void main(String[] args) {

        // Create a Queue to hold customer names
        Queue<String> customers = new LinkedList<>();

        // 1. Add five customers
        customers.add("Alice");
        customers.add("Bob");
        customers.add("Carol");
        customers.add("David");
        customers.add("Emma");

        // 2. Display the customer Queue
        System.out.println("Customer Queue: " + customers);

        // 3. Display the first customer waiting
        System.out.println("First customer waiting: " + customers.peek());

        // 4. Serve (remove) the first customer
        String served = customers.poll();
        System.out.println("Served customer: " + served);

        // 5. Add a new customer
        customers.add("Frank");
        System.out.println("New customer added: Frank");

        // 6. Display the updated Queue
        System.out.println("Updated Queue: " + customers);
    }
}
