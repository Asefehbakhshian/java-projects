package com.javacourse;

public class RowSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] numbers = {
	            {10, 20, 30},
	            {40, 50, 60},
	            {70, 80, 90}
	        };

	        for (int i = 0; i < 3; i++) {
	            int rowSum = 0;

	            for (int j = 0; j < 3; j++) {
	                rowSum = rowSum + numbers[i][j];
	            }

	            System.out.println("Sum of row " + i + " = " + rowSum);
	        }
	    }
	}