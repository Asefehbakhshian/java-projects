package com.javacourse;
import java.util.ArrayList;
public class CombineLists {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		  ArrayList<Integer> list1 = new ArrayList<>();
	        ArrayList<Integer> list2 = new ArrayList<>();

	        list1.add(10);
	        list1.add(20);
	        list1.add(30);

	        list2.add(40);
	        list2.add(50);
	        list2.add(60);

	        // Combine: add everything from list2 into list1
	        list1.addAll(list2);

	        System.out.println("Final list: " + list1);
	        System.out.println("Total elements: " + list1.size());
	    }
	}
