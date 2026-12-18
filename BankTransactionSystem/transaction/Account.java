package transaction;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Account {
    private String accountNumber;
    private double balance;
    private List<String> transactionHistory;

    public Account(String accountNumber, double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        this.transactionHistory.add(String.format("Account opened with initial balance: %.2f", initialBalance));
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public List<String> getTransactionHistory() {
        return Collections.unmodifiableList(transactionHistory);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        String entry = String.format("Deposited: %.2f | Balance: %.2f", amount, balance);
        transactionHistory.add(entry);
        System.out.println("Successfully deposited " + String.format("%.2f", amount));
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance! Available balance: " + String.format("%.2f", balance));
            return;
        }
        balance -= amount;
        String entry = String.format("Withdrawn: %.2f | Balance: %.2f", amount, balance);
        transactionHistory.add(entry);
        System.out.println("Successfully withdrawn " + String.format("%.2f", amount));
    }
}
