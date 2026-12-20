package com.javacourse;
public class RemoveDuplicates {
	public static void main(String[] args) {
		int[] numbers = {1, 2, 2, 3, 4, 4, 5};

        // Show the original array
        System.out.print("Original Array: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        int[] unique = new int[numbers.length];
        int count = 0;

        // Find duplicates and build the unique array
        System.out.print("Duplicate Elements: ");
        for (int i = 0; i < numbers.length; i++) {
            boolean exists = false;

            for (int j = 0; j < count; j++) {
                if (unique[j] == numbers[i]) {
                    exists = true;
                    break;
                }
            }

            if (exists) {
                System.out.print(numbers[i] + " ");
            } else {
                unique[count] = numbers[i];
                count++;
            }
        }
        System.out.println();

        // Show the array without duplicates
        System.out.print("Unique Array: ");
        for (int i = 0; i < count; i++) {
            System.out.print(unique[i] + " ");
        }
    }
}
