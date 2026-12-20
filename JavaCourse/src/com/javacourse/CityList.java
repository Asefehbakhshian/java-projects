package com.javacourse;
import java.util.LinkedList;

public class CityList {
    public static void main(String[] args) {

        LinkedList<String> cities = new LinkedList<>();

        cities.add("Toronto");
        cities.add("Brampton");
        cities.add("Mississauga");

        cities.addFirst("Scarborough");
        cities.addLast("Oakville");

        System.out.println(cities);

        cities.removeFirst();

        System.out.println(cities);
        System.out.println(cities.getFirst());
        System.out.println(cities.getLast());
    }
}
