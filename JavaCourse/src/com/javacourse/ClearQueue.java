package com.javacourse;
import java.util.LinkedList;
import java.util.Queue;
public class ClearQueue {
    public static void main(String[] args) {
        // Create a Queue to hold product names
        Queue<String> products = new LinkedList<>();
        // 1. Add five products
        products.add("Laptop");
        products.add("Phone");
        products.add("Tablet");
        products.add("Monitor");
        products.add("Keyboard");
        // 2. Display the original Queue
        System.out.println("Original Queue: " + products);
        // 3. Remove the first product using poll()
        String removed = products.poll();
        System.out.println("Removed product: " + removed);
        System.out.println("Queue after poll(): " + products);
        // 4. Remove all remaining elements using clear()
        products.clear();
        System.out.println("Queue after clear(): " + products);
        // 5. Check whether the Queue is empty using isEmpty()
        System.out.println("Is the Queue empty? " + products.isEmpty());
    }
}
