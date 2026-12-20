package com.javacourse;

public class ShoppingDiscount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double purchaseAmount = 600;
        boolean premiumMember = true;

        if (purchaseAmount < 500) {

            if (premiumMember) {
                System.out.println("20% Discount Applied");
            } else {
                System.out.println("10% Discount Applied");
            }

        } else {
            System.out.println("No Discount");
        }
    }

	}
