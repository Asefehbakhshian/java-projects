package com.javacourse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

public class OrderManagement {

    public static void main(String[] args) {

        // 1. Add five customers to the ArrayList
        ArrayList<String> customers = new ArrayList<>();
        customers.add("Asefeh");
        customers.add("Bob");
        customers.add("Raj");
        customers.add("David");
        customers.add("Elizabeth");

        // 2. Add six products to the HashMap
        HashMap<Integer, String> products = new HashMap<>();
        products.put(101, "Laptop");
        products.put(102, "T-Shirt");
        products.put(103, "Rice");
        products.put(104, "Phone");
        products.put(105, "Sofa");
        products.put(106, "Jeans");

        // 3. Add product categories (some are repeated)
        HashSet<String> categories = new HashSet<>();
        categories.add("Electronics");
        categories.add("Clothing");
        categories.add("Grocery");
        categories.add("Electronics");
        categories.add("Furniture");
        categories.add("Clothing");

        // 4. Display only unique categories
        System.out.println("Unique categories: " + categories);

        // 5. Add five order IDs to the Queue
        Queue<Integer> orders = new LinkedList<>();
        orders.add(5001);
        orders.add(5002);
        orders.add(5003);
        orders.add(5004);
        orders.add(5005);

        // 6. Process two orders using poll()
        System.out.println("\nProcessing order: " + orders.poll());
        System.out.println("Processing order: " + orders.poll());

        // 7. Add two new orders
        orders.add(5006);
        orders.add(5007);

        // 8. Display all customers, products, categories and pending orders
        System.out.println("\nCustomers: " + customers);
        System.out.println("Products: " + products);
        System.out.println("Categories: " + categories);
        System.out.println("Pending orders: " + orders);

        // 9. Display the totals
        System.out.println("\nTotal customers: " + customers.size());
        System.out.println("Total products: " + products.size());
        System.out.println("Total categories: " + categories.size());
        System.out.println("Total pending orders: " + orders.size());
    }
}
