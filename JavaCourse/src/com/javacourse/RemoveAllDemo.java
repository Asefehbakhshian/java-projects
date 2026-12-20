package com.javacourse;
import java.util.ArrayList;
public class RemoveAllDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 ArrayList<Integer> list1 = new ArrayList<>();
	        ArrayList<Integer> list2 = new ArrayList<>();

	        list1.add(10);
	        list1.add(20);
	        list1.add(30);
	        list1.add(40);
	        list1.add(50);

	        list2.add(20);
	        list2.add(40);

	        System.out.println("Original list1: " + list1);

	        // Remove from list1 every value that is in list2
	        list1.removeAll(list2);

	        System.out.println("Updated list1: " + list1);
	    }
	}
