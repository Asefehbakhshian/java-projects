package com.javacourse;
import java.util.Scanner;
public class SearchNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[5];
        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < 5; i++) {
            numbers[i] = sc.nextInt();
        }
        System.out.println("Enter number to search:");
        int search = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < 5; i++) {
            if (numbers[i] == search) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("Number found in the array");
        } else {
            System.out.println("Number not found in the array");
        }

        sc.close();
    }
}
