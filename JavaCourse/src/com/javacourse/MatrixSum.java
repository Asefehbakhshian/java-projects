package com.javacourse;
public class MatrixSum {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] numbers = {
	            {10, 20, 30},
	            {40, 50, 60},
	            {70, 80, 90}
	        };
	        int sum = 0;
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                sum = sum + numbers[i][j];
	            }
	        }

	        System.out.println("Sum of all elements = " + sum);
	    }
	}