package com.javacourse;
import java.util.ArrayList;
public class SalaryList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 ArrayList<Integer> salaries = new ArrayList<>();

	        // 1. Add salaries
	        salaries.add(25000);
	        salaries.add(35000);
	        salaries.add(40000);
	        salaries.add(30000);
	        salaries.add(45000);

	        System.out.println("Original salaries: " + salaries);

	        // 2. Update second employee's salary (index 1)
	        salaries.set(1, 38000);

	        // 3. Remove the salary 30000
	        salaries.remove(Integer.valueOf(30000));

	        // 4. Check if 45000 exists
	        if (salaries.contains(45000)) {
	            System.out.println("45000 exists in the list");
	        } else {
	            System.out.println("45000 is not found");
	        }

	        // 5. Display all salaries
	        System.out.println("Final salaries: " + salaries);
	    }
	}