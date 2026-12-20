package com.javacourse;

public class BankAccount {
    private double balance;   // private: only this class can change it

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Withdrawal of " + amount + " failed: insufficient balance");
        } else {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        }
    }

    void displayBalance() {
        System.out.println("Current balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount acc = new BankAccount();   // create object

        acc.deposit(1000);
        acc.displayBalance();

        acc.withdraw(300);
        acc.displayBalance();

        acc.withdraw(2000);   // more than the balance, so it is refused
        acc.displayBalance();
    }
}