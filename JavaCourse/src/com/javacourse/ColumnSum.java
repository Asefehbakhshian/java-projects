package com.javacourse;

public class ColumnSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] numbers = {
	            {10, 20, 30},
	            {40, 50, 60},
	            {70, 80, 90}
	        };

	        for (int j = 0; j < 3; j++) {
	            int colSum = 0;

	            for (int i = 0; i < 3; i++) {
	                colSum = colSum + numbers[i][j];
	            }

	            System.out.println("Sum of column " + j + " = " + colSum);
	        }
	    }
	}
