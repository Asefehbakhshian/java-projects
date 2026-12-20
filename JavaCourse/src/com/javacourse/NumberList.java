package com.javacourse;
import java.util.ArrayList;

public class NumberList {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        System.out.println("Original list: " + list);

        list.remove(2);

        list.remove(Integer.valueOf(50));

        System.out.println("Remaining elements: " + list);
    }
}
