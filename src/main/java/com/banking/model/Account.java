package com.banking.model;
public class Account {
    private long accountNumber;
    private int customerId;
    private String type;
    private double balance;
    
    public Account(long accountNumber, int customerId, String type, double balance) {
        this.accountNumber = accountNumber;
        this.customerId = customerId;
        this.type = type;
        this.balance = balance;
    }
    public long getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }
}
