package com.bank.logger;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Transaction {
    private String type;
    private double amount;
    private String date;

    public Transaction(String type, double amount, String date) {
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    @Override
    public String toString() {
        return date + " | " + type + " | ₹" + amount;
    }
}

public class Main {
    static List<Transaction> transactions = new ArrayList<>();
    static double balance = 0.0;

    static void deposit(double amount, String date) {
        balance += amount;
        transactions.add(new Transaction("Deposit", amount, date));
        System.out.println("✅ Deposited ₹" + amount);
    }

    static void withdraw(double amount, String date) {
        if (amount <= balance) {
            balance -= amount;
            transactions.add(new Transaction("Withdraw", amount, date));
            System.out.println("✅ Withdrawn ₹" + amount);
        } else {
            System.out.println("❌ Insufficient balance!");
        }
    }

    static void showTransactions() {
        System.out.println("\n--- TRANSACTION HISTORY ---");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
        System.out.println("Current Balance: ₹" + balance);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Deposit\n2. Withdraw\n3. Show Transactions\n4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                System.out.print("Enter amount: ");
                double amt = sc.nextDouble();
                sc.nextLine();
                System.out.print("Enter date (dd/mm/yyyy): ");
                String date = sc.nextLine();
                deposit(amt, date);
            } 
            else if (choice == 2) {
                System.out.print("Enter amount: ");
                double amt = sc.nextDouble();
                sc.nextLine();
                System.out.print("Enter date (dd/mm/yyyy): ");
                String date = sc.nextLine();
                withdraw(amt, date);
            } 
            else if (choice == 3) {
                showTransactions();
            } 
            else if (choice == 4) {
                System.out.println("💰 Thank you for using the Bank Transaction Logger!");
                break;
            } 
            else {
                System.out.println("Invalid option!");
            }
        }
        sc.close();
    }
}
