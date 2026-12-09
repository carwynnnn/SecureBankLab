package com.example.securebank.utils;

import java.util.Locale;

public class AppConfig {
    public static final String DEMO_USER = "demo_user";
    public static final String DEMO_PASS = "demo123";
    public static final String ENVIRONMENT = "Training";
    public static final String DEMO_ACCOUNT = "LAB-002";
    public static final long DEMO_AMOUNT = 500000L;

    /** 50000000 -> "50.000.000 đ" */
    public static String formatVnd(long value) {
        return String.format(Locale.US, "%,d", value).replace(',', '.') + " đ";
    }

    /** 500000 -> "+500.000 đ", -500000 -> "-500.000 đ" */
    public static String formatSigned(long value) {
        return (value >= 0 ? "+" : "-") + formatVnd(Math.abs(value));
    }
}
