package com.example.securebank.service;

public class BankService {

    public long getDemoBalance() {
        return 50000000L;
    }

    public int getDemoFee() {
        return 10000;
    }

    public int getDemoScore() {
        return 100;
    }

    public String getAppStatus() {
        return "Original";
    }

    public String classifyScore(int score) {
        if (score >= 80) {
            return "PASS";
        }
        return "FAIL";
    }
}
