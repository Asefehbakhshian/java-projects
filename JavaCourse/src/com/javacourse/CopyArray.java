package com.javacourse;
public class CopyArray {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	        int[] original = {1, 2, 3, 4, 5};
	        int[] copy = new int[5];
	        for (int i = 0; i < 5; i++) {
	            copy[i] = original[i];
	        }
	        System.out.println("Original array:");
	        for (int i = 0; i < 5; i++) {
	            System.out.print(original[i] + " ");
	        }
	        System.out.println();
	        System.out.println("Copied array:");
	        for (int i = 0; i < 5; i++) {
	            System.out.print(copy[i] + " ");
	        }
	    }
	}
