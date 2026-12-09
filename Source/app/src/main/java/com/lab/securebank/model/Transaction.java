package com.lab.securebank.model;

public class Transaction {
    private final String id;
    private final String type;
    private final String counterparty;
    private final String accountNumber;
    private final String bank;
    private final String note;
    private final long amount;
    private final int fee;
    private final String time;
    private final String status;

    public Transaction(String id, String type, String counterparty, String accountNumber,
                       String bank, String note, long amount, int fee,
                       String time, String status) {
        this.id = id;
        this.type = type;
        this.counterparty = counterparty;
        this.accountNumber = accountNumber;
        this.bank = bank;
        this.note = note;
        this.amount = amount;
        this.fee = fee;
        this.time = time;
        this.status = status;
    }

    public String getId() { return id; }

    public String getType() { return type; }

    public String getCounterparty() { return counterparty; }

    public String getAccountNumber() { return accountNumber; }

    public String getBank() { return bank; }

    public String getNote() { return note; }

    public long getAmount() { return amount; }

    public int getFee() { return fee; }

    public String getTime() { return time; }

    public String getStatus() { return status; }

    /** Tong tien tru = so tien chuyen + phi. */
    public long getTotal() { return amount + fee; }
}
