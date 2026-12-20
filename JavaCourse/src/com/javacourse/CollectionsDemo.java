package com.javacourse;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.HashMap;
public class CollectionsDemo {
    public static void main(String[] args) {
        // 1. List - keeps order, allows duplicates
        ArrayList<String> names = new ArrayList<>();
        names.add("Asefeh");
        names.add("Raj");
        names.add("Asefeh");
        System.out.println("List: " + names);
        System.out.println("List item at index 1: " + names.get(1));
        // 2. Set - no duplicates
        HashSet<String> cities = new HashSet<>();
        cities.add("Toronto");
        cities.add("Ottawa");
        cities.add("Toronto");
        System.out.println("Set: " + cities);
        // 3. Queue - smallest comes out first
        PriorityQueue<Integer> numbers = new PriorityQueue<>();
        numbers.add(30);
        numbers.add(10);
        numbers.add(20);
        System.out.println("Queue first out: " + numbers.poll());
        // 4. Map - key-value pairs
        HashMap<Integer, String> students = new HashMap<>();
        students.put(101, "Asefeh");
        students.put(102, "Raj");
        System.out.println("Map: " + students);
        System.out.println("Map value for key 102: " + students.get(102));
    }
}