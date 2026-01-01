/*
6. Banking System

Build a class Bank with a non-static inner class Account. 
Each account should store account number, holder name, and balance.
 The Bank class should:

· Create new accounts

· Deposit and withdraw money

· Display account details

Add a static nested class AuditTrail to:

· Log transactions

· Generate a summary of all account activities
 */

import java.util.Scanner;

class Bank {
    Account[] accounts = new Account[10];
    int accountCount = 0;

    // New account create 
    void createAccount(int accNo, String holderName, double balance) {
        accounts[accountCount] = new Account(accNo, holderName, balance);
        accountCount++;
        AuditTrail.logTransaction("Account created for " + holderName + " (AccNo: " + accNo + ", Balance: " + balance + ")");
    }

    // Deposit
    void deposit(int accNo, double amount) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].accountNumber == accNo) {
                accounts[i].balance += amount;
                System.out.println("₹" + amount + " deposited into AccNo: " + accNo);
                AuditTrail.logTransaction("Deposit of " + amount + " into AccNo: " + accNo);
                return;
            }
        }
        System.out.println("Account not found!");
    }

    // Withdraw
    void withdraw(int accNo, double amount) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].accountNumber == accNo) {
                if (accounts[i].balance >= amount) {
                    accounts[i].balance -= amount;
                    System.out.println("₹" + amount + " withdrawn from AccNo: " + accNo);
                    AuditTrail.logTransaction("Withdrawal of " + amount + " from AccNo: " + accNo);
                } else {
                    System.out.println("Insufficient balance!");
                }
                return;
            }
        }
        System.out.println("Account not found!");
    }

    // Display
    void displayAccounts() {
        for (int i = 0; i < accountCount; i++) {
            accounts[i].displayInfo();
        }
    }

    // Non-static 
    class Account {
        int accountNumber;
        String holderName;
        double balance;

        Account(int accNo, String holderName, double balance) {
            this.accountNumber = accNo;
            this.holderName = holderName;
            this.balance = balance;
        }

        void displayInfo() {
            System.out.println("AccNo: " + accountNumber + ", Holder: " + holderName + ", Balance: " + balance);
        }
    }

    // Static nested class for logging
    static class AuditTrail {
        static String[] logs = new String[50];
        static int logCount = 0;

        static void logTransaction(String message) {
            logs[logCount] = message;
            logCount++;
        }

        static void showSummary() {
            System.out.println("\n=== Audit Trail ===");
            for (int i = 0; i < logCount; i++) {
                System.out.println((i + 1) + ". " + logs[i]);
            }
        }
    }
}

class TestMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        bank.createAccount(101, "Alice", 5000);
        bank.createAccount(102, "Bob", 3000);

        bank.deposit(101, 1500);
        bank.withdraw(102, 1000);
        bank.withdraw(101, 7000); 

        System.out.println("\n--- Account Details ---");
        bank.displayAccounts();

        Bank.AuditTrail.showSummary(); 
    }
}
