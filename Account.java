package com.elevatelabs.internship;


import java.util.ArrayList;
import java.util.List;

public class Account {
    private int accountNumber;
    private String accountHolder;
    private double balance;
    private List<String> transactions;

    public Account(int accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
        transactions.add("Account created with balance: " + initialBalance);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add("Deposited: " + amount + " | Balance: " + balance);
            System.out.println("✅ Deposited " + amount + ". New Balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactions.add("Withdrew: " + amount + " | Balance: " + balance);
            System.out.println("Withdrawn " + amount + ". New Balance: " + balance);
        } else {
            System.out.println("-Insufficient balance or invalid amount.");
        }
    }

    public double getBalance() {
        return balance;
    }

    public void printTransactions() {
        System.out.println("\n--- Transaction History for " + accountHolder + " ---");
        for (String t : transactions) {
            System.out.println(t);
        }
    }

   
    public String toString() {
        return "Account No: " + accountNumber + " | Holder: " + accountHolder + " | Balance: " + balance;
    }
}
