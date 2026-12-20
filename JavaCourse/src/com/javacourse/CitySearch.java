package com.javacourse;
import java.util.ArrayList;
public class CitySearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 ArrayList<String> cities = new ArrayList<>();

	        cities.add("Toronto");
	        cities.add("Ottawa");
	        cities.add("Brampton");
	        cities.add("Hamilton");
	        cities.add("Markham");

	        System.out.println("Cities: " + cities);

	        // Check if Toronto exists
	        if (cities.contains("Toronto")) {
	            System.out.println("Toronto is in the list");
	        } else {
	            System.out.println("Toronto is not found");
	        }

	        // Find the index of Brampton
	        int index = cities.indexOf("Brampton");

	        if (index != -1) {
	            System.out.println("Brampton is at index " + index);
	        } else {
	            System.out.println("Brampton is not found");
	        }
	    }
	}
