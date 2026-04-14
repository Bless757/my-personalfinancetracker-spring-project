package com.philasande.personalfinancetracker;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class BankAccount {

    private double balance = 0.0;
    private final List<String> transactions = new ArrayList<>();

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }
        balance += amount;
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        transactions.add("[" + time + "] Deposited: R " + String.format("%.2f", amount));
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds.");
        }
        balance -= amount;
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        transactions.add("[" + time + "] Withdrew: R " + String.format("%.2f", amount));
    }

    public double getBalance() {
        return balance;
    }

    public List<String> getTransactions() {
        return new ArrayList<>(transactions);
    }

    public void clearTransactions() {
        transactions.clear();
        balance = 0.0;
    }
}