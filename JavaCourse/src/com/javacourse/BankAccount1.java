package com.javacourse;
import java.util.Scanner;

public class BankAccount1 {
    String accountNumber;
    String accountHolderName;
    double balance;

    BankAccount1(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Withdrawal failed. Insufficient balance.");
        } else {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        }
    }

    void displayAccountInfo() {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + balance);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter account number: ");
        String number = input.nextLine();

        System.out.print("Enter account holder name: ");
        String name = input.nextLine();

        System.out.print("Enter initial balance: ");
        double initialBalance = input.nextDouble();

        BankAccount1 account = new BankAccount1(number, name, initialBalance);

        System.out.println("\n--- Account Details ---");
        account.displayAccountInfo();

        System.out.print("\nEnter amount to deposit: ");
        double depositAmount = input.nextDouble();
        account.deposit(depositAmount);

        System.out.print("\nEnter amount to withdraw: ");
        double withdrawAmount = input.nextDouble();
        account.withdraw(withdrawAmount);

        System.out.println("\n--- Updated Account Details ---");
        account.displayAccountInfo();

        input.close();
    }
}