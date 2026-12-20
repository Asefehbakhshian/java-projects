package com.javacourse;
import java.util.Scanner;
public class ShoppingBill {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String customerName = input.nextLine();

        System.out.print("Enter product name: ");
        String productName = input.nextLine();

        System.out.print("Enter product price: ");
        double price = input.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = input.nextInt();

        double subtotal = price * quantity;
        double hst = subtotal * 0.13;
        double finalBill = subtotal + hst;

        System.out.println("\n--- Customer Bill ---");

        System.out.println("Customer Name: " + customerName);
        System.out.println("Product Name: " + productName);
        System.out.printf("Product Price: $%.2f%n" , price);
        System.out.println("Quantity: " + quantity);
        System.out.printf("Subtotal: $%.2f%n" , subtotal);
        System.out.printf("HST (13%%): $%.2f%n" , hst);
        System.out.printf("Final Bill: $%.2f%n" , finalBill);

        input.close();
	}

}
