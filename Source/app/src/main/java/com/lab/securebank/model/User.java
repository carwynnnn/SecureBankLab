package com.lab.securebank.model;

public class User {
    private final String username;
    private final String displayName;
    private final String accountNumber;

    public User(String username, String displayName, String accountNumber) {
        this.username = username;
        this.displayName = displayName;
        this.accountNumber = accountNumber;
    }

    public String getUsername() { return username; }

    public String getDisplayName() { return displayName; }

    public String getAccountNumber() { return accountNumber; }
}
