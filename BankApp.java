package com.elevatelabs.internship;


import java.util.ArrayList;
import java.util.Scanner;

public class BankApp {
    private static ArrayList<Account> accounts = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Bank Account Simulation =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. View All Accounts");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> depositMoney();
                case 3 -> withdrawMoney();
                case 4 -> viewBalance();
                case 5 -> viewTransactions();
                case 6 -> viewAllAccounts();
                case 7 -> System.out.println("Exiting... Thank you!");
                default -> System.out.println("❌ Invalid choice! Try again.");
            }
        } while (choice != 7);
    }

    private static void createAccount() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        Account account = new Account(accNo, name, balance);
        accounts.add(account);
        System.out.println("✅ Account created successfully!");
    }

    private static void depositMoney() {
        Account acc = findAccount();
        if (acc != null) {
            System.out.print("Enter amount to deposit: ");
            double amt = sc.nextDouble();
            acc.deposit(amt);
        }
    }

    private static void withdrawMoney() {
        Account acc = findAccount();
        if (acc != null) {
            System.out.print("Enter amount to withdraw: ");
            double amt = sc.nextDouble();
            acc.withdraw(amt);
        }
    }

    private static void viewBalance() {
        Account acc = findAccount();
        if (acc != null) {
            System.out.println("💰 Current Balance: " + acc.getBalance());
        }
    }

    private static void viewTransactions() {
        Account acc = findAccount();
        if (acc != null) {
            acc.printTransactions();
        }
    }

    private static void viewAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("⚠️ No accounts found.");
        } else {
            for (Account a : accounts) {
                System.out.println(a);
            }
        }
    }

    private static Account findAccount() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        for (Account a : accounts) {
            if (a.toString().contains("Account No: " + accNo)) {
                return a;
            }
        }
        System.out.println("❌ Account not found.");
        return null;
    }
}
